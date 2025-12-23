package main.java.com.app.collector.test;

import java.time.LocalDate;
import java.util.List;
import main.java.com.app.collector.crawler.*;
import main.java.com.app.collector.fetcher.*;
import main.java.com.app.collector.manager.collectormanager;
import main.java.com.app.collector.model.NewsPostRaw;
import main.java.com.app.collector.parser.NewsPostParser;
import main.java.com.app.collector.scraper.*;
import main.java.com.app.processor.NewsPostPreprocessor;
import main.java.com.app.processor.model.NewsPostCleaned;
import main.java.com.app.persistence.csv.CsvWriter;

public class CollectorTestMain {

    public static void main(String[] args) {
        // 1. Khởi tạo các thành phần thu thập (Collector)
        htmlFetcher fetcher = new SeleniumHtmlFetcher();
        Crawler crawler = new VnExpressSeleniumCrawler();
        Scraper scraper = new VnExpressNewsScraper();
        NewsPostParser parser = new NewsPostParser();
        collectormanager manager = new collectormanager(crawler, fetcher, scraper, parser);

        // 2. Khởi tạo bộ tiền xử lý (Preprocessor)
        NewsPostPreprocessor preprocessor = new NewsPostPreprocessor();

        // 3. Thiết lập thông số chạy
        String keyword = "yagi";
        LocalDate from = LocalDate.of(2024, 9, 6);
        LocalDate to = LocalDate.of(2024, 9, 10);

        System.out.println("--- STARTING COLLECTION ---");
        List<NewsPostRaw> rawPosts = manager.collect(keyword, from, to);
        System.out.println("Raw posts collected: " + rawPosts.size());

        // 4. CHẠY PREPROCESSOR (Phần mới thêm vào)
        System.out.println("--- STARTING PREPROCESSING ---");
        List<NewsPostCleaned> cleanedPosts = preprocessor.processAll(rawPosts);
        System.out.println("Cleaned posts after filtering: " + cleanedPosts.size());

        // 5. XUẤT RA 2 FILE ĐỂ SO SÁNH
        String rawPath = "C:/Users/ADMIN/eclipse-workspace/DisasterWatch/src/main/java/com/app/data/vnexpress_yagi_RAW.csv";
        String cleanedPath = "C:/Users/ADMIN/eclipse-workspace/DisasterWatch/src/main/java/com/app/data/vnexpress_yagi_CLEANED.csv";

        // Ghi dữ liệu thô
        CsvWriter.writeNewsPosts(rawPosts, rawPath);
        // Ghi dữ liệu sạch
        CsvWriter.writeCleanedPosts(cleanedPosts, cleanedPath);

        System.out.println("--- PROCESS COMPLETED ---");
        System.out.println("Check and compare: ");
        System.out.println("1. Raw file: " + rawPath);
        System.out.println("2. Cleaned file: " + cleanedPath);
        
        ((SeleniumHtmlFetcher)fetcher).close();
    }
}