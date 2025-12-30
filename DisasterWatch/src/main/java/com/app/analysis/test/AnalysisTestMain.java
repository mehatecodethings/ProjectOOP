package main.java.com.app.analysis.test;

import main.java.com.app.analysis.service.DamageAnalysisService;
import main.java.com.app.analysis.util.CsvReader;
import main.java.com.app.analysis.model.ProcessedPostRow;
import main.java.com.app.analysis.model.DamageTimeSeriesResult;

import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;

public class AnalysisTestMain {

    public static void main(String[] args) {

        // 1. Read processed CSV
        List<ProcessedPostRow> rows = CsvReader.read(
                Path.of("data/vnexpress_yagi.csv")
        );

        // 2. Create service
        DamageAnalysisService service = new DamageAnalysisService();

        // 3. Analyze all time (per-day default)
        DamageTimeSeriesResult allTimeResult =
                service.analyzeAllTime(rows);

        // 4. Analyze custom period (demo-style)
        DamageTimeSeriesResult customResult =
                service.analyzeCustomPeriod(
                        rows,
                        LocalDateTime.of(2024, 9, 6, 0, 0),
                        LocalDateTime.of(2024, 9, 10, 23, 59)
                );

        // 5. Temporary console output (for testing)
        System.out.println("ALL TIME:");
        allTimeResult.getDailyCounts()
                .forEach((day, map) ->
                        System.out.println(day + " -> " + map));

        System.out.println("\nCUSTOM PERIOD:");
        customResult.getDailyCounts()
                .forEach((day, map) ->
                        System.out.println(day + " -> " + map));
    }
}
