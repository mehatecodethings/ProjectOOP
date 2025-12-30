package main.java.com.app.analysis.logic;

import main.java.com.app.analysis.model.DamageRegionResult;
import main.java.com.app.analysis.model.ProcessedPostRow;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DamageTypeRegionAnalyzer {

    public DamageRegionResult analyze(
            List<ProcessedPostRow> posts,
            String targetRegion
    ) {

        Map<String, Integer> counts = new HashMap<>();

        for (ProcessedPostRow post : posts) {

            if (post.getRegion() == null) continue;

            if (!post.getRegion().equalsIgnoreCase(targetRegion)) {
                continue;
            }

            counts.merge(
                    post.getDamageType(),
                    1,
                    Integer::sum
            );
        }

        return new DamageRegionResult(counts);
    }
}
