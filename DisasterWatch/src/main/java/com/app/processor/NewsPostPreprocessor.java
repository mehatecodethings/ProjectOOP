package main.java.com.app.processor;

import main.java.com.app.collector.model.NewsPostRaw;
import main.java.com.app.processor.model.NewsPostCleaned;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class NewsPostPreprocessor implements Preprocessor {

    @Override
    public NewsPostCleaned process(NewsPostRaw raw) {
    	if (raw == null) return null;
        NewsPostCleaned cleaned = new NewsPostCleaned();

        // 1. CHUẨN HÓA VĂN BẢN (Xóa khoảng trắng thừa, ký tự lạ)
        cleaned.setTitle(cleanText(raw.getTitle()));
        cleaned.setContent(cleanText(raw.getContent()));
        cleaned.setUrl(raw.getUrl());

        // 2. LOGIC RELIABLE
        boolean hasTitle = !cleaned.getTitle().isEmpty();
        boolean hasContent = cleaned.getContent().length() > 100; // Nội dung phải dài hơn 100 ký tự mới coi là tin tức
        boolean hasDate = raw.getPublishedTime() != null; // Có ngày tháng thật từ web
        
        // Tin cậy khi có ít nhất tiêu đề và nội dung đủ dài
        cleaned.setReliable(hasTitle && hasContent);

        // 3. DATA ENRICHMENT (Làm giàu dữ liệu)
        // Ví dụ: Tự động gán mức độ nghiêm trọng dựa trên từ khóa trong nội dung
        if (cleaned.getContent().toLowerCase().contains("khẩn cấp") || 
            cleaned.getContent().toLowerCase().contains("thảm họa")) {
            cleaned.setKeyword(raw.getKeyword() + "_URGENT");
        } else {
            cleaned.setKeyword(raw.getKeyword());
        }

        cleaned.setPublishedTime(raw.getPublishedTime()); // Giữ nguyên null để dễ debug lỗi scraper
        return cleaned;
    }

    @Override
    public List<NewsPostCleaned> processAll(List<NewsPostRaw> raws) {
        if (raws == null) return new ArrayList<>();
        return raws.stream()
                .map(this::process)
                .filter(post -> post != null && post.isReliable())
                .collect(Collectors.toList());
    }

    private String cleanText(String input) {
        if (input == null || input.isBlank()) return "";
        
        // Loại bỏ HTML tags còn sót lại (nếu có)
        String cleaned = input.replaceAll("<[^>]*>", "");
        
        // Loại bỏ ký tự đặc biệt gây lỗi CSV/Database
        cleaned = cleaned.replace("\n", " ").replace("\r", " ");
        
        // Thay thế nhiều khoảng trắng bằng 1 khoảng trắng
        cleaned = cleaned.replaceAll("\\s+", " ");
        
        return cleaned.trim();
    }
}