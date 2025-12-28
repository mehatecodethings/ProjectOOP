package main.java.com.app.processor.logic;

import main.java.com.app.collector.model.NewsPostRaw;
import main.java.com.app.processor.model.NewsPostProcessed;
import java.util.ArrayList;
import java.util.List;

public class DamageTypeProcessor {

    public List<NewsPostProcessed> processAll(List<NewsPostRaw> rawPosts) {
        List<NewsPostProcessed> processedList = new ArrayList<>();
        for (NewsPostRaw raw : rawPosts) {
            processedList.add(process(raw));
        }
        return processedList;
    }

    private NewsPostProcessed process(NewsPostRaw raw) {
        NewsPostProcessed processed = new NewsPostProcessed();
        processed.setUrl(raw.getUrl());
        processed.setTitle(raw.getTitle());
        processed.setContent(raw.getContent());
        processed.setPublishedTime(raw.getPublishedTime());
        
        // Phân loại Damage Type
        processed.setDamageType(categorizeDamage(raw.getTitle() + " " + raw.getContent()));
        
        return processed;
    }

    private String categorizeDamage(String text) {
        String lowerText = text.toLowerCase();

        // 1. Thiệt hại về Người (Ưu tiên cao nhất)
        if (lowerText.contains("chết") || lowerText.contains("tử vong") || 
            lowerText.contains("mất tích") || lowerText.contains("bị thương") || 
            lowerText.contains("nạn nhân")) {
            return "HUMAN_LOSS";
        }

        // 2. Thiệt hại về Tài sản & Cơ sở hạ tầng
        if (lowerText.contains("sập nhà") || lowerText.contains("tốc mái") || 
            lowerText.contains("hư hỏng") || lowerText.contains("đổ nát") || 
            lowerText.contains("cầu cống") || lowerText.contains("sạt lở")) {
            return "PROPERTY_DAMAGE";
        }

        // 3. Thiệt hại về Nông nghiệp
        if (lowerText.contains("hoa màu") || lowerText.contains("lúa") || 
            lowerText.contains("gia súc") || lowerText.contains("thủy sản") || 
            lowerText.contains("diện tích ngập")) {
            return "AGRICULTURE";
        }

        // 4. Thiệt hại chung/Kinh tế
        if (lowerText.contains("tỷ đồng") || lowerText.contains("ước tính") || 
            lowerText.contains("thiệt hại kinh tế")) {
            return "ECONOMIC_LOSS";
        }

        return "GENERAL_INFO"; // Thông tin chung về bão nhưng không nêu rõ thiệt hại
    }
}