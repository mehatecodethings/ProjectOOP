package main.java.com.app.collector.test;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;

import main.java.com.app.collector.crawler.Crawler;
import main.java.com.app.collector.crawler.VnExpressSeleniumCrawler;
import main.java.com.app.collector.fetcher.SeleniumHtmlFetcher;
import main.java.com.app.collector.fetcher.htmlFetcher;
import main.java.com.app.collector.manager.collectormanager;
import main.java.com.app.collector.model.NewsPostRaw;
import main.java.com.app.collector.parser.NewsPostParser;
import main.java.com.app.collector.scraper.Scraper;
import main.java.com.app.collector.scraper.VnExpressNewsScraper;
import main.java.com.app.persistence.csv.CsvWriter;

public class CollectorTestMain {

    public static void main(String[] args) {

        htmlFetcher fetcher = new SeleniumHtmlFetcher();

        Crawler crawler = new VnExpressSeleniumCrawler();

        Scraper scraper = new VnExpressNewsScraper();

        NewsPostParser parser = new NewsPostParser();

        collectormanager manager =
            new collectormanager(crawler, fetcher, scraper, parser);
        
        String keyword = "yagi";
        LocalDate from = LocalDate.of(2024, 9, 6);
        LocalDate to   = LocalDate.of(2024, 9, 10);
        
        List<String> urls = crawler.crawl(keyword, from, to);
        System.out.println("CRAWLED URLS: " + urls.size());
        urls.forEach(System.out::println);
        
        List<NewsPostRaw> posts = manager.collect(keyword, from, to);


        for (NewsPostRaw post : posts) {
            System.out.println("TITLE: " + post.getTitle());
            System.out.println("TIME : " + post.getPublishedTime());
            System.out.println("URL  : " + post.getUrl());
            System.out.println("----------------------------------");
        }

        String outputPath = "C:/Users/ADMIN/eclipse-workspace/DisasterWatch/src/main/java/com/app/data/vnexpress_yagi.csv";

        CsvWriter.writeNewsPosts(posts, outputPath);
    }
}
