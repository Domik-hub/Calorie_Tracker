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

    @GetMapping("/today")
    public DailyLog getToday() {
        return calorieService.getTodayLog();
    }

    @PostMapping("/meal")
    public Meal addMeal(@RequestParam String name, @RequestParam String food, @RequestParam int cal) {
        return calorieService.addMealToToday(name, food, cal);
    }

    @PostMapping("/activity")
    public Activity addActivity(@RequestParam String type, @RequestParam String name, @RequestParam int burned) {
        return calorieService.addActivityToToday(type, name, burned);
    }

    @GetMapping("/all")
    public List<DailyLog> getAll() {
        return calorieService.getAllLogs();
    }

    @DeleteMapping("/meal/{id}")
    public String deleteMeal(@PathVariable Long id) {
        calorieService.deleteMeal(id);
        return "Запись с ID " + id + " успешно удалена";
    }
}