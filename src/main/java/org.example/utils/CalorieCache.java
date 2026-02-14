package org.example.utils;

import org.example.model.DailyLog;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CalorieCache {
    private static CalorieCache instance;

    private final Map<String, List<DailyLog>> cacheMap;

    private CalorieCache() {
        this.cacheMap = new ConcurrentHashMap<>();
    }

    public static synchronized CalorieCache getInstance() {
        if (instance == null) {
            instance = new CalorieCache();
        }
        return instance;
    }

    public List<DailyLog> getlogs() {
        return cacheMap.get("all_logs");
    }

    public void setLogs(List<DailyLog> logs) {
        cacheMap.put("all_logs", logs);
    }

    public void clear() {
        cacheMap.clear();
        System.out.println(" CACHE CLEARED ");
    }
}
