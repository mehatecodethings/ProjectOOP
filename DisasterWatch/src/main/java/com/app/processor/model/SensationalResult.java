package main.java.com.app.processor.model;

public class SensationalResult {
    private double score;
    private String label; // "SENSATIONAL" hoặc "NORMAL"
    private String reason; // Lý do bị chấm điểm cao

    public SensationalResult(double score, String label, String reason) {
        this.score = score;
        this.label = label;
        this.reason = reason;
    }

    // Getters
    public double getScore() { return score; }
    public String getLabel() { return label; }
    public String getReason() { return reason; }
}