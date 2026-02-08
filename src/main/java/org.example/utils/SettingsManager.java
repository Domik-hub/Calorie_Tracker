package utils;

import lombok.Getter;

@Getter
public class SettingsManager{
    // 1. Приватное статическое поле
    private static SettingsManager instance;
    private int globalCalorieLimit = 2000;

    // 2. Приватный конструктор (никто не может создать объект через new)
    private SettingsManager() {}

    // 3. Публичный статический метод (точка доступа)
    public static synchronized SettingsManager getInstance() {
        if (instance == null) {
            instance = new SettingsManager();
        }
        return instance;
    }

}