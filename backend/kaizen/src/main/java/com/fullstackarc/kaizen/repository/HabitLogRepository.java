package com.fullstackarc.kaizen.repository;

import com.fullstackarc.kaizen.entity.HabitLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface HabitLogRepository extends JpaRepository<HabitLog, Long> {
    List<HabitLog> findByHabitIdOrderByDateDesc(Long habitId);
    Optional<HabitLog> findByHabitIdAndDate(Long habitId, LocalDate date);
    List<HabitLog> findByHabitIdAndDateBetween(Long habitId, LocalDate start, LocalDate end);
}