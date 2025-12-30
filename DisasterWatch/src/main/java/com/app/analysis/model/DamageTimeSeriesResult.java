package main.java.com.app.analysis.model;

import java.time.LocalDate;
import java.util.Map;

public class DamageTimeSeriesResult {

    private final Map<LocalDate, Map<String, Integer>> dailyCounts;

    public DamageTimeSeriesResult(Map<LocalDate, Map<String, Integer>> dailyCounts) {
        this.dailyCounts = dailyCounts;
    }

    public Map<LocalDate, Map<String, Integer>> getDailyCounts() {
        return dailyCounts;
    }
}