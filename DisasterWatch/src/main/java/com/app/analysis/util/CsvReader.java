package main.java.com.app.analysis.util;

import main.java.com.app.analysis.model.ProcessedPostRow;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {

    public static List<ProcessedPostRow> read(Path path) {
        List<ProcessedPostRow> rows = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            reader.readLine(); // skip header
            String line;

            while ((line = reader.readLine()) != null) {
                String[] p = splitCsv(line);
                if (p.length < 6) continue;

                rows.add(new ProcessedPostRow(
                        p[0],
                        LocalDateTime.parse(p[1]),
                        p[3],
                        p[5]
                ));
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to read CSV", e);
        }

        return rows;
    }

    private static String[] splitCsv(String line) {
        return line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);
    }
}
