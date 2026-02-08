package org.example.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "meals")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Meal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Transient
    @JsonIgnore
    private int calories;
    @ManyToOne
    @JoinColumn(name = "daily_log_id")
    @JsonIgnore
    private DailyLog dailyLog;

    @OneToMany(mappedBy = "meal", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Fooditem> foodItems = new ArrayList<>();

    public int getCalories() {
        return  foodItems.stream().mapToInt(Fooditem::getCalories).sum();
    }
}