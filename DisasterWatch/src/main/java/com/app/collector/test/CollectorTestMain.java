package main.java.com.app.collector.test;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import main.java.com.app.collector.crawler.Crawler;
import main.java.com.app.collector.crawler.VnExpressCrawler;
import main.java.com.app.collector.fetcher.SeleniumHtmlFetcher;
import main.java.com.app.collector.fetcher.htmlFetcher;
import main.java.com.app.collector.manager.collectormanager;
import main.java.com.app.collector.model.NewsPostRaw;
import main.java.com.app.collector.parser.NewsPostParser;
import main.java.com.app.collector.scraper.Scraper;
import main.java.com.app.collector.scraper.NewsScraper;
import main.java.com.app.persistence.csv.CsvWriter;
import main.java.com.app.collector.crawler.ThanhnienCrawler;
import main.java.com.app.collector.crawler.TuoitreCrawler;

public class CollectorTestMain {

    public static void main(String[] args) {

        htmlFetcher fetcher = new SeleniumHtmlFetcher();

        Crawler vnexpresscrawler = new VnExpressCrawler();
        //Crawler thanhniencrawler = new ThanhnienCrawler();
        //Crawler tuoitrecrawler = new TuoitreCrawler();

        Scraper scraper = new NewsScraper();

        NewsPostParser parser = new NewsPostParser();

        collectormanager vnexpressmanager =
            new collectormanager(vnexpresscrawler, fetcher, scraper, parser);
        /*collectormanager thanhnienmanager =
                new collectormanager(thanhniencrawler, fetcher, scraper, parser);
        /*collectormanager tuoitremanager =
                //new collectormanager(tuoitrecrawler, fetcher, scraper, parser);*/

        
        String keyword = "yagi";
        LocalDate from = LocalDate.of(2024, 9, 6);
        LocalDate to   = LocalDate.of(2024, 9, 10);
                
        List<NewsPostRaw> vnexpressposts = vnexpressmanager.collect(keyword, from, to);
        //List<NewsPostRaw> thanhnienposts = thanhnienmanager.collect(keyword, from, to);
        //List<NewsPostRaw> tuoitreposts = tuoitremanager.collect(keyword, from, to);


        for (NewsPostRaw post : vnexpressposts) {
            System.out.println("TITLE: " + post.getTitle());
            System.out.println("TIME : " + post.getPublishedTime());
            System.out.println("URL  : " + post.getUrl());
            //System.out.println("CONTENT :");
            //System.out.println(post.getContent());
            System.out.println("----------------------------------");
        }

        /*for (NewsPostRaw post : thanhnienposts) {
            System.out.println("TITLE: " + post.getTitle());
            System.out.println("TIME : " + post.getPublishedTime());
            System.out.println("URL  : " + post.getUrl());
            System.out.println("CONTENT :");
            System.out.println(post.getContent());
            System.out.println("----------------------------------");
        }	
        /*for (NewsPostRaw post : tuoitreposts) {
            System.out.println("TITLE: " + post.getTitle());
            System.out.println("TIME : " + post.getPublishedTime());
            System.out.println("URL  : " + post.getUrl());
            System.out.println("CONTENT :");
            System.out.println(post.getContent());
            System.out.println("----------------------------------");
        }*/
        
        List<NewsPostRaw> posts = new ArrayList<>();
        
        posts.addAll(vnexpressposts);
        //posts.addAll(thanhnienposts);
        //posts.addAll(tuoitreposts);

        String rawPath = "C:/Users/ADMIN/eclipse-workspace/DisasterWatch/src/main/java/com/app/data/vnexpress_yagi.csv";
        CsvWriter.writeNewsPosts(posts, rawPath);
        
        
        main.java.com.app.processor.logic.DamageTypeProcessor damageProcessor = new main.java.com.app.processor.logic.DamageTypeProcessor();
        List<main.java.com.app.processor.model.NewsPostProcessed> processedPosts = damageProcessor.processAll(vnexpressposts);
        
        String processedPath = "C:/Users/ADMIN/eclipse-workspace/DisasterWatch/src/main/java/com/app/data/vnexpress_yagi_DAMAGE_CATEGORIZED.csv";
        CsvWriter.writeProcessedPosts(processedPosts, processedPath);

        System.out.println("--- HOÀN THÀNH ---");
        
        
        main.java.com.app.processor.analyzer.SensationalAnalyzer sensationalAnalyzer = 
            new main.java.com.app.processor.analyzer.SensationalAnalyzer();

        String sensationalPath = "C:/Users/ADMIN/eclipse-workspace/DisasterWatch/src/main/java/com/app/data/vnexpress_sensational_report.csv";

        CsvWriter.writeSensationalReport(vnexpressposts, sensationalAnalyzer, sensationalPath);

        System.out.println("Sensational Report saved to: " + sensationalPath);
    }
}
