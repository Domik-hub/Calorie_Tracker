package org.example.repository;

import org.example.model.DailyLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface DailyLogRepository extends JpaRepository<DailyLog, Long> {
    // Поиск лога по дате — это важно для нашего API
    Optional<DailyLog> findByDate(LocalDate date);
}