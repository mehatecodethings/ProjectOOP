package main.java.com.app.collector.crawler;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import main.java.com.app.collector.scraper.NewsScraper;
import main.java.com.app.collector.scraper.Scraper;

import java.time.LocalDate;
import java.util.*;

public class DantriCrawler extends BaseSeleniumCollector implements Crawler {

    private static final int MAX_RESULTS = 500;
    private static final String SEARCH_URL =
            "https://dantri.com.vn/tim-kiem/yagi.htm";

    private final Scraper scraper = new NewsScraper();

    @Override
    public List<String> crawl(String keyword, LocalDate from, LocalDate to) {

        String kw = keyword == null ? "" : keyword.trim().toLowerCase();
        Set<String> results = new LinkedHashSet<>();

        open();

        try {
            driver.get(String.format(SEARCH_URL, kw));
            waitMs(3000);

            int page = 1;

            while (results.size() < MAX_RESULTS) {

                System.out.println("=== DANTTri PAGE " + page + " ===");

                List<WebElement> links = driver.findElements(
                        By.cssSelector("a[href^='https://dantri.com.vn/']")
                );

                List<String> urls = new ArrayList<>();
                for (WebElement el : links) {
                    String href = el.getAttribute("href");
                    if (href == null) continue;
                    if (!href.endsWith(".htm")) continue;
                    urls.add(href);
                }

                for (String url : urls) {
                    if (results.size() >= MAX_RESULTS) break;
                    if (results.contains(url)) continue;

                    try {
                        driver.get(url);
                        waitMs(1500);

                        Map<String, String> raw =
                                scraper.scrape(driver.getPageSource());

                        String content = raw.getOrDefault("content", "").toLowerCase();
                        if (!kw.isEmpty() && !content.contains(kw)) continue;

                        results.add(url);

                        System.out.println("[SCRAPED] " + raw.get("title"));

                    } catch (Exception e) {
                        System.out.println("[SKIP] " + url);
                    }
                }

                // next page
                List<WebElement> next = driver.findElements(
                        By.cssSelector("a.page-item.next")
                );
                if (next.isEmpty()) break;

                next.get(0).click();
                waitMs(2500);
                page++;
            }

        } finally {
            close();
        }

        return new ArrayList<>(results);
    }
}
