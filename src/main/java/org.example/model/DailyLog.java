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

    private Integer calorieLimit;

    @OneToMany(mappedBy = "dailyLog", cascade = CascadeType.ALL)
    private List<Meal> meals = new ArrayList<>();

    @OneToMany(mappedBy = "dailyLog", cascade = CascadeType.ALL)
    private List<Activity> activities = new ArrayList<>();

    public int getNetCalories() {

        int consumed = meals.stream()
                .mapToInt(meal -> meal.getCalories())
                .sum();

        int burned = activities.stream()
                .mapToInt(activity -> activity.getBurnedCalories())
                .sum();

        return consumed - burned;
    }
}