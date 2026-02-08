package org.example.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "activity_type")
public class Activity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    protected String name;
    protected String type;
    protected int burnedCalories;

    @ManyToOne
    @JoinColumn(name = "daily_log_id")
    @JsonIgnore
    private DailyLog dailyLog;

    public void setName(String name) { this.name = name; }
    public String getName() { return name; }

    public void setBurnedCalories(int burnedCalories) { this.burnedCalories = burnedCalories; }
    public int getBurnedCalories() {
        return this.burnedCalories;
    }

    public void setDailyLog(DailyLog dailyLog) { this.dailyLog = dailyLog; }

    public void setType(String type) {
        this.type = type;
    }

    public void setDistance(double value) {
        this.burnedCalories = (int) Math.round(value);
    }

    public void setCaloriesBurned(int burned) {
        this.burnedCalories = burned;
    }
}