package org.example.patterns;

import org.example.model.*;
import org.springframework.stereotype.Component;

@Component
public class ActivityFactory {


    public Activity createActivity(String type, String name, double value) {
        if ("CARDIO".equalsIgnoreCase(type)) {
            CardioActivity ca = new CardioActivity();
            ca.setName(name);
            ca.setBurnedCalories((int) (value * 60)); // Считаем тут
            return ca;
        } else if ("STRENGTH".equalsIgnoreCase(type)) {
            StrengthActivity sa = new StrengthActivity();
            sa.setName(name);
            sa.setBurnedCalories((int) (value * 7)); // Считаем тут
            return sa;
        }
        throw new IllegalArgumentException("Unknown activity type");
    }
}