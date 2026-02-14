package org.example.service;

import org.example.model.*;
import org.example.patterns.*;
import org.example.repository.*;
import org.example.utils.CalorieCache; // Импорт нашего Singleton-кэша
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CalorieService {

    @Autowired
    private DailyLogRepository logRepository;

    @Autowired
    private MealRepository mealRepository;

    @Autowired
    private ActivityRepository activityRepository;

    @Autowired
    private ActivityFactory activityFactory;

    public List<DailyLog> getAllLogs() {
        CalorieCache cache = CalorieCache.getInstance();

        List<DailyLog> cachedData = cache.getlogs();
        if (cachedData != null) {
            return cachedData;
        }

        List<DailyLog> logsFromDb = logRepository.findAll();

        cache.setLogs(logsFromDb);
        return logsFromDb;
    }

    public DailyLog getTodayLog() {
        LocalDate today = LocalDate.now();
        return logRepository.findByDate(today).orElseGet(() -> {
            DailyLog newLog = new DailyLog();
            newLog.setDate(today);
            newLog.setCalorieLimit(SettingsManager.getInstance().getDailyCalorieLimit());

            CalorieCache.getInstance().clear();
            return logRepository.save(newLog);
        });
    }

    public Meal addMealToToday(String name, String foodName, int calories) {
        DailyLog today = getTodayLog();

        Meal meal = new MealBuilder()
                .setName(name)
                .setDailyLog(today)
                .addFood(foodName, calories)
                .build();

        Meal savedMeal = mealRepository.save(meal);
        CalorieCache.getInstance().clear();
        return savedMeal;
    }
    public void deleteMeal(Long id) {
        mealRepository.deleteById(id);
        CalorieCache.getInstance().clear();
    }

    public Activity addActivityToToday(String type, String name, int burned) {
        DailyLog today = getTodayLog();

        Activity activity = activityFactory.createActivity(type, name, burned);
        activity.setDailyLog(today);

        Activity savedActivity = activityRepository.save(activity);
        CalorieCache.getInstance().clear();
        return savedActivity;
    }

    public Activity addActivity(Long logId, String type, String name, double value) {
        DailyLog log = logRepository.findById(logId)
                .orElseThrow(() -> new RuntimeException("Лог не найден"));

        Activity activity = new Activity();
        activity.setName(name);
        activity.setType(type);
        activity.setDistance(value);
        activity.setDailyLog(log);

        int burned = ("CARDIO".equalsIgnoreCase(type)) ? (int)(value * 60) : (int)(value * 7);
        activity.setBurnedCalories(burned);

        Activity saved = activityRepository.save(activity);
        CalorieCache.getInstance().clear();
        return saved;
    }
}