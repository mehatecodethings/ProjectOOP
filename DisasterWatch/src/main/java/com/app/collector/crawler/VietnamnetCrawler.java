package main.java.com.app.collector.crawler;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import main.java.com.app.collector.scraper.Scraper;
import main.java.com.app.collector.scraper.NewsScraper;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class VietnamnetCrawler extends BaseSeleniumCollector implements Crawler {

    private static final int MAX_RESULTS = 500;

    private static final String SEARCH_URL =
            "https://vietnamnet.vn/tim-kiem-p%d?q=%s";

    private final Scraper scraper = new NewsScraper();

    @Override
    public List<String> crawl(String keyword, LocalDate from, LocalDate to) {

        String kw = (keyword == null || keyword.isBlank())
                ? ""
                : keyword.trim();

        Set<String> results = new LinkedHashSet<>();

        int maxPages = 11;
        int currentPage = 0;

        open();

        try {
            while (currentPage < maxPages && results.size() < MAX_RESULTS) {

                String searchUrl = String.format(SEARCH_URL, currentPage, kw);
                System.out.println("=== SEARCH PAGE p" + currentPage + " ===");
                driver.get(searchUrl);
                waitMs(3000);

                List<WebElement> links = driver.findElements(
                        By.cssSelector("a[href^='https://vietnamnet.vn/']")
                );

                int before = results.size();

                for (WebElement el : links) {
                    String href = el.getAttribute("href");
                    if (href == null || href.isBlank()) continue;

                    if (!href.matches("https://vietnamnet\\.vn/.+-\\d+\\.html"))
                        continue;

                    results.add(href);
                }

                int added = results.size() - before;
                System.out.println("Found " + added + " new articles");

                if (added == 0) {
                    System.out.println("No new articles found, stopping pagination.");
                    break;
                }

                currentPage++;
            }

        } finally {
            close();
        }

        return new ArrayList<>(results);
    }
}
