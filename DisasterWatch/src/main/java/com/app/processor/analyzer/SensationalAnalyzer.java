package main.java.com.app.processor.analyzer;

import main.java.com.app.collector.model.NewsPostRaw;
import main.java.com.app.processor.model.SensationalResult;
import java.util.HashMap;
import java.util.Map;

public class SensationalAnalyzer {

    // Định nghĩa các nhóm từ khóa và trọng số tương ứng
    private static final Map<String, Double> KEYWORDS_WEIGHTS = new HashMap<>();

    static {
        // CẤP ĐỘ 1: Cực đoan(Trọng số: 5.0)
        KEYWORDS_WEIGHTS.put("xóa sổ", 5.0);
        KEYWORDS_WEIGHTS.put("san phẳng", 5.0);
        KEYWORDS_WEIGHTS.put("tang thương", 5.0);
        KEYWORDS_WEIGHTS.put("thảm họa lịch sử", 5.0);
        KEYWORDS_WEIGHTS.put("kinh hoàng", 5.0);
        KEYWORDS_WEIGHTS.put("chết chóc", 5.0);
        KEYWORDS_WEIGHTS.put("hủy diệt", 5.0);
        KEYWORDS_WEIGHTS.put("ác mộng", 5.0);
        KEYWORDS_WEIGHTS.put("thảm khốc", 5.0);
        KEYWORDS_WEIGHTS.put("ám ảnh", 5.0);
        KEYWORDS_WEIGHTS.put("rúng động", 5.0);

        // CẤP ĐỘ 2: Mạnh/Kịch tính hóa (Trọng số: 3.0)
        KEYWORDS_WEIGHTS.put("cuồng phong", 3.0);
        KEYWORDS_WEIGHTS.put("càn quét", 3.0);
        KEYWORDS_WEIGHTS.put("tan hoang", 3.0);
        KEYWORDS_WEIGHTS.put("nghẹt thở", 3.0);
        KEYWORDS_WEIGHTS.put("trắng tay", 3.0);
        KEYWORDS_WEIGHTS.put("chống chọi", 3.0);
        KEYWORDS_WEIGHTS.put("khốc liệt", 3.0);

        // CẤP ĐỘ 3: Nhẹ/Kích thích tò mò (Trọng số: 1.5)
        KEYWORDS_WEIGHTS.put("khoảnh khắc", 1.5);
        KEYWORDS_WEIGHTS.put("cận cảnh", 1.5);
        KEYWORDS_WEIGHTS.put("kỳ tích", 1.5);
        KEYWORDS_WEIGHTS.put("hé lộ", 1.5);
        KEYWORDS_WEIGHTS.put("xót xa", 1.5);
        KEYWORDS_WEIGHTS.put("khó tin", 1.5);
        KEYWORDS_WEIGHTS.put("sự cố", 1.5);
        KEYWORDS_WEIGHTS.put("dấu vết", 1.5);
        KEYWORDS_WEIGHTS.put("phía sau", 1.5);
        KEYWORDS_WEIGHTS.put("lời kể", 1.5);
    }

    public SensationalResult analyze(NewsPostRaw post) {
        double totalScore = 0;
        StringBuilder detectedWords = new StringBuilder();

        String title = post.getTitle().toLowerCase();
        String content = post.getContent().toLowerCase();

        // Duyệt qua danh sách từ khóa để tính điểm
        for (Map.Entry<String, Double> entry : KEYWORDS_WEIGHTS.entrySet()) {
            String word = entry.getKey();
            double weight = entry.getValue();

            // Kiểm tra trong tiêu đề (Title) - Nhân đôi trọng số vì tiêu đề là nơi gây chú ý nhất
            if (title.contains(word)) {
                totalScore += (weight * 2); 
                detectedWords.append("[Tiêu đề: ").append(word).append("] ");
            } 
            // Kiểm tra trong nội dung (Content) - Giữ nguyên trọng số
            else if (content.contains(word)) {
                totalScore += weight;
                detectedWords.append("[Nội dung: ").append(word).append("] ");
            }
        }

        // Phân loại nhãn dựa trên tổng điểm
        // Giả sử ngưỡng (Threshold) là 6.0 điểm
        String label = (totalScore >= 6.0) ? "SENSATIONAL" : "NORMAL";
        
        String reason = detectedWords.length() > 0 
                        ? "Phát hiện từ nhạy cảm: " + detectedWords.toString() 
                        : "Không phát hiện từ khóa nghi vấn";

        return new SensationalResult(totalScore, label, reason);
    }
}