package org.example.service;

import org.example.model.*;
import org.example.model.Activity;
import org.example.model.DailyLog;
import org.example.model.Meal;
import org.example.patterns.*;
import org.example.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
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
    private ActivityFactory ActivityFactory;

    // Получить или создать лог на сегодня
    public DailyLog getTodayLog() {
        LocalDate today = LocalDate.now();
        return logRepository.findByDate(today).orElseGet(() -> {
            DailyLog newLog = new DailyLog();
            newLog.setDate(today);
            // Используем SINGLETON для получения лимита калорий
            newLog.setCalorieLimit(SettingsManager.getInstance().getDailyCalorieLimit());
            return logRepository.save(newLog);
        });
    }

    // Добавить прием пищи через BUILDER
    public Meal addMealToToday(String name, String foodName, int calories) {
        DailyLog today = getTodayLog();

        // Используем наш кастомный BUILDER
        Meal meal = new MealBuilder()
                .setName(name)
                .setDailyLog(today)
                .addFood(foodName, calories)
                .build();

        return mealRepository.save(meal);
    }
    public List<DailyLog> getAllLogs() {
        return logRepository.findAll();
    }

    public void deleteMeal(Long id) {
        mealRepository.deleteById(id);
    }
    public Activity addActivity(Long logId, String type, String name, double value) {
        // 1. Находим лог за сегодня
        DailyLog log = logRepository.findById(logId)
                .orElseThrow(() -> new RuntimeException("Лог не найден"));

        // 2. Создаем активность
        Activity activity = new Activity();
        activity.setName(name);
        activity.setType(type);
        activity.setDistance(value); // Тут записываем КМ или МИНУТЫ
        activity.setDailyLog(log);

        // 3. Считаем калории по формуле
        int burned = 0;
        if ("CARDIO".equalsIgnoreCase(type)) {
            // Логика для Кардио: 60 ккал за 1 км
            burned = (int) (value * 60);
        } else if ("STRENGTH".equalsIgnoreCase(type)) {
            // Логика для Силовых: 7 ккал за 1 минуту
            burned = (int) (value * 7);
        } else {
            // Дефолт, если опечатался
            burned = (int) (value * 5);
        }

        activity.setBurnedCalories(burned);

        // 4. Сохраняем
        return activityRepository.save(activity);
    }

    public Activity addActivityToToday(String type, String name, int burned) {
        DailyLog today = getTodayLog();

        // Вызываем у ЭКЗЕМПЛЯРА (маленькая буква) и передаем нужные данные
        Activity activity = ActivityFactory.createActivity(type, name, burned);

        activity.setDailyLog(today);
        return activityRepository.save(activity); // Теперь всё должно быть ок
    }
}