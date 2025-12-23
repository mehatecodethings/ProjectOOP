package main.java.com.app.persistence.csv;

import main.java.com.app.collector.model.NewsPostRaw;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;

public class CsvWriter {

    public static void writeNewsPosts(
            List<NewsPostRaw> posts,
            String outputFilePath
    ) {

        Path path = Paths.get(outputFilePath);

        try {
            // 1. Create parent directories if not exist
            Files.createDirectories(path.getParent());

            // 2. Write CSV
            try (BufferedWriter writer = Files.newBufferedWriter(
                    path,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING
            )) {

                // Header
                writer.write("title,published_time,url");
                writer.newLine();

                // Rows
                for (NewsPostRaw post : posts) {
                    writer.write(csv(post.getTitle()));
                    writer.write(",");
                    writer.write(csv(String.valueOf(post.getPublishedTime())));
                    writer.write(",");
                    writer.write(csv(post.getUrl()));
                    writer.newLine();
                }
            }

            System.out.println("CSV saved to: " + path.toAbsolutePath());

        } catch (IOException e) {
            throw new RuntimeException("Failed to write CSV: " + path, e);
        }
    }

    private static String csv(String value) {
        if (value == null) return "\"\"";
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
    
    public static void writeCleanedPosts(
            List<main.java.com.app.processor.model.NewsPostCleaned> posts,
            String outputFilePath
    ) {
        java.nio.file.Path path = java.nio.file.Paths.get(outputFilePath);
        try {
            java.nio.file.Files.createDirectories(path.getParent());
            try (java.io.BufferedWriter writer = java.nio.file.Files.newBufferedWriter(
                    path, java.nio.charset.StandardCharsets.UTF_8)) {
                
                // Header (thêm cột Reliability để kiểm tra)
                writer.write("title,published_time,url,keyword,is_reliable");
                writer.newLine();

                for (main.java.com.app.processor.model.NewsPostCleaned post : posts) {
                    writer.write(csv(post.getTitle()));
                    writer.write(",");
                    writer.write(csv(String.valueOf(post.getPublishedTime())));
                    writer.write(",");
                    writer.write(csv(post.getUrl()));
                    writer.write(",");
                    writer.write(csv(post.getKeyword()));
                    writer.write(",");
                    writer.write(csv(String.valueOf(post.isReliable())));
                    writer.newLine();
                }
            }
            System.out.println("CLEANED CSV saved to: " + path.toAbsolutePath());
        } catch (java.io.IOException e) {
            throw new RuntimeException("Failed to write Cleaned CSV", e);
        }
    }
}
