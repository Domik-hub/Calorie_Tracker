package org.example.patterns;

import org.example.model.*;
import java.util.ArrayList;

public class MealBuilder {
    private String name;
    private DailyLog dailyLog;
    private ArrayList<Fooditem> items = new ArrayList<>();

    public MealBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public MealBuilder setDailyLog(DailyLog log) {
        this.dailyLog = log;
        return this;
    }

    public MealBuilder addFood(String foodName, int calories) {
        Fooditem item = new Fooditem();
        item.setName(foodName);
        item.setCalories(calories);
        this.items.add(item);
        return this;
    }

    public Meal build() {
        Meal meal = new Meal();
        meal.setName(this.name);
        meal.setDailyLog(this.dailyLog);
        meal.setFoodItems(this.items);
        // Устанавливаем обратную связь для Hibernate
        items.forEach(item -> item.setMeal(meal));
        return meal;
    }
}