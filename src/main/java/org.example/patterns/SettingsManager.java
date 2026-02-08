package org.example.patterns;

public class SettingsManager {
    private static SettingsManager instance;
    private int dailyCalorieLimit = 2000;

    private SettingsManager() {}

    public static synchronized SettingsManager getInstance() {
        if (instance == null) {
            instance = new SettingsManager();
        }
        return instance;
    }

    public int getDailyCalorieLimit() { return dailyCalorieLimit; }
    public void setDailyCalorieLimit(int limit) { this.dailyCalorieLimit = limit; }
}