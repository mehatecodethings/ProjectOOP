package main.java.com.app.analysis.model;

import java.util.Map;

public class DamageRegionResult {

    private final Map<String, Integer> damageCounts;

    public DamageRegionResult(Map<String, Integer> damageCounts) {
        this.damageCounts = damageCounts;
    }

    public Map<String, Integer> getDamageCounts() {
        return damageCounts;
    }

    public int getTotal() {
        return damageCounts.values().stream().mapToInt(i -> i).sum();
    }
}