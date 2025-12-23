package main.java.com.app.processor;

import main.java.com.app.collector.model.NewsPostRaw;
import main.java.com.app.processor.model.NewsPostCleaned;
import java.util.List;

public interface Preprocessor {
    NewsPostCleaned process(NewsPostRaw raw);
    List<NewsPostCleaned> processAll(List<NewsPostRaw> raws);
}