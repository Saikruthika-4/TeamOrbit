package com.example.backend.model;

import java.util.Map;

public class ProductivityStats {
    private double daily;
    private double weekly;
    private double monthly;
    private double yearly;
    private double overall;
    private Map<String, Double> history;

    public ProductivityStats() {}

    public ProductivityStats(double daily, double weekly, double monthly, double yearly, double overall) {
        this.daily = daily;
        this.weekly = weekly;
        this.monthly = monthly;
        this.yearly = yearly;
        this.overall = overall;
    }

    public double getDaily() { return daily; }
    public void setDaily(double daily) { this.daily = daily; }

    public double getWeekly() { return weekly; }
    public void setWeekly(double weekly) { this.weekly = weekly; }

    public double getMonthly() { return monthly; }
    public void setMonthly(double monthly) { this.monthly = monthly; }

    public double getYearly() { return yearly; }
    public void setYearly(double yearly) { this.yearly = yearly; }

    public double getOverall() { return overall; }
    public void setOverall(double overall) { this.overall = overall; }

    public Map<String, Double> getHistory() { return history; }
    public void setHistory(Map<String, Double> history) { this.history = history; }
}
