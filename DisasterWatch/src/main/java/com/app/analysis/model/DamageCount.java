package main.java.com.app.analysis.model;

public class DamageCount {
    private final String damageType;
    private final int count;

    public DamageCount(String damageType, int count) {
        this.damageType = damageType;
        this.count = count;
    }

    public String getDamageType() {
        return damageType;
    }

    public int getCount() {
        return count;
    }
}
