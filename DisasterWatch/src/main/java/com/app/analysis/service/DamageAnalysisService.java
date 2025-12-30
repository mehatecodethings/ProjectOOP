package main.java.com.app.analysis.service;

import main.java.com.app.analysis.logic.DamageTypeTimeAnalyzer;
import main.java.com.app.analysis.model.DamageRegionResult;
import main.java.com.app.analysis.model.DamageTimeSeriesResult;
import main.java.com.app.analysis.model.ProcessedPostRow;
import main.java.com.app.analysis.logic.DamageTypeRegionAnalyzer;


import java.time.LocalDateTime;
import java.util.List;

public class DamageAnalysisService {

    private final DamageTypeTimeAnalyzer analyzer = new DamageTypeTimeAnalyzer();
    //private final DamageTypeRegionAnalyzer regionAnalyzer = new DamageTypeRegionAnalyzer();

    public DamageTimeSeriesResult analyzeAllTime(
            List<ProcessedPostRow> posts
    ) {
        return analyzer.analyze(
        		posts,
        		LocalDateTime.MIN,
        		LocalDateTime.MAX);
    }

    public DamageTimeSeriesResult analyzeCustomPeriod(
    		List<ProcessedPostRow> posts,
    		LocalDateTime from,
    		LocalDateTime to
    ) {
        return analyzer.analyze(posts, from, to);
    }
    
    /*public DamageRegionResult analyzeByRegion(
    		List<ProcessedPostRow> posts,
            String region
    ) {
        return regionAnalyzer.analyze(posts, region);
    }*/
    
}
