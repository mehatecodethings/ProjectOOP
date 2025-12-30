package main.java.com.app.analysis.logic;

import main.java.com.app.analysis.model.DamageTimeSeriesResult;
import main.java.com.app.analysis.model.ProcessedPostRow;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DamageTypeTimeAnalyzer {

    public DamageTimeSeriesResult analyze(
            List<ProcessedPostRow> posts,
            LocalDateTime from,
            LocalDateTime to
    ) {

        Map<LocalDate, Map<String, Integer>> result = new HashMap<>();

        for (ProcessedPostRow post : posts) {

            LocalDateTime time = post.getPublishedTime();

            if (time.isBefore(from) || time.isAfter(to)) {
                continue;
            }

            LocalDate day = time.toLocalDate();

            result
                .computeIfAbsent(day, d -> new HashMap<>())
                .merge(post.getDamageType(), 1, Integer::sum);
        }

        return new DamageTimeSeriesResult(result);
    }
}
