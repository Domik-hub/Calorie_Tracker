package org.example.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "daily_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class DailyLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private LocalDate date;

    // Цель по калориям (будет приходить из Singleton настроек)
    private Integer calorieLimit;

    // Связь 1-ко-многим: Один день — много приемов пищи [cite: 71]
    @OneToMany(mappedBy = "dailyLog", cascade = CascadeType.ALL)
    private List<Meal> meals = new ArrayList<>();

    // Связь 1-ко-многим: Один день — много тренировок
    @OneToMany(mappedBy = "dailyLog", cascade = CascadeType.ALL)
    private List<Activity> activities = new ArrayList<>();
    // Добавь это в DailyLog.java
    public int getNetCalories() {
        // Считаем сумму калорий из списка еды
        int consumed = meals.stream()
                .mapToInt(meal -> meal.getCalories())
                .sum();

        // Считаем сумму сожженного из списка тренировок
        int burned = activities.stream()
                .mapToInt(activity -> activity.getBurnedCalories())
                .sum();

        // Возвращаем остаток (Чистые калории)
        return consumed - burned;
    }
}