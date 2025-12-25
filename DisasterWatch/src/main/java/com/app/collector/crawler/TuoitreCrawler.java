package main.java.com.app.collector.crawler;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import main.java.com.app.collector.scraper.Scraper;
import main.java.com.app.collector.scraper.NewsScraper;

import java.time.LocalDate;
import java.util.*;

public class TuoitreCrawler extends BaseSeleniumCollector implements Crawler {

    private static final int MAX_RESULTS = 500;
    private static final String SEARCH_URL ="https://tuoitre.vn/tim-kiem.htm?q=%s&page=%d";

    private final Scraper scraper = new NewsScraper();

    @Override
    public List<String> crawl(String keyword, LocalDate from, LocalDate to) {

    	String kw = (keyword == null || keyword.isBlank())
                ? ""
                : keyword.trim();
        
        Set<String> results = new LinkedHashSet<>();
        int maxPages = 50;
        int currentPage = 1;
        
        open();

        try {
        	String searchUrl = String.format(SEARCH_URL,kw, currentPage);
            driver.get(searchUrl);
            waitMs(5000);

            while (currentPage <= maxPages && results.size() < MAX_RESULTS) {

                System.out.println("=== SEARCH PAGE " + currentPage + " ===");

                List<String> pageUrls = new ArrayList<>();

                List<WebElement> links = driver.findElements(
                	    By.cssSelector("a[href^='https://tuoitre.vn/']")
                	);

                	for (WebElement el : links) {
                	    String href = el.getAttribute("href");
                	    if (href == null || href.isBlank()) continue;

                	    if (!href.matches("https://tuoitre\\.vn/.+-\\d+\\.htm")) continue;

                	    pageUrls.add(href);
                	}

                
                for (String href : pageUrls) {
                    if (results.size() >= MAX_RESULTS) break;
                    if (results.contains(href)) continue;

                    try {
                        driver.get(href);
                        waitMs(1500);

                        String html = driver.getPageSource();
                        if (html == null || html.isBlank()) continue;

                        Map<String, String> raw = scraper.scrape(html);

                        String title = raw.getOrDefault("title", "");
                        String content = raw.getOrDefault("content", "");
                        String time = raw.getOrDefault("time", "");

                        if (!kw.isEmpty()) {
                            String haystack = (title + " " + content).toLowerCase();
                            if (!haystack.contains(kw.toLowerCase())) continue;
                        }

                        results.add(href);

                        System.out.println("[SCRAPED]");
                        System.out.println("TITLE: " + title);
                        System.out.println("TIME : " + time);
                        System.out.println("LEN  : " + content.length());
                        System.out.println("CONTENT :" + content);

                    } catch (Exception e) {
                        System.out.println("[SKIP] " + href);
                    }
                }

                currentPage++;

                if (currentPage > maxPages) {
                    break;
                }

                String nextPageUrl = String.format(SEARCH_URL, kw, currentPage);
                driver.get(nextPageUrl);
                waitMs(3000);
                
            }

        } finally {
            close();
        }

        return new ArrayList<>(results);
    }
}
