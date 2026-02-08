package org.example.controller;

import org.example.model.*;
import org.example.service.CalorieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/calories")
public class CalorieController {

    @Autowired
    private CalorieService calorieService;

    // 1. Получить лог за сегодня (GET)
    @GetMapping("/today")
    public DailyLog getToday() {
        return calorieService.getTodayLog();
    }

    // 2. Добавить еду (POST)
    @PostMapping("/meal")
    public Meal addMeal(@RequestParam String name, @RequestParam String food, @RequestParam int cal) {
        return calorieService.addMealToToday(name, food, cal);
    }

    // 3. Добавить тренировку (POST)
    // type может быть "CARDIO" или "STRENGTH"
    @PostMapping("/activity")
    public Activity addActivity(@RequestParam String type, @RequestParam String name, @RequestParam int burned) {
        return calorieService.addActivityToToday(type, name, burned);
    }

    // 4. Посмотреть все дни (GET)
    @GetMapping("/all")
    public List<DailyLog> getAll() {
        return calorieService.getAllLogs();
    }

    // 5. Удалить прием пищи по ID (DELETE)
    @DeleteMapping("/meal/{id}")
    public String deleteMeal(@PathVariable Long id) {
        calorieService.deleteMeal(id);
        return "Запись с ID " + id + " успешно удалена";
    }
}