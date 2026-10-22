
package kr.co.ticketon.schedule.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.co.ticketon.schedule.entity.PerformanceSchedule;
import kr.co.ticketon.schedule.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;

    public List<PerformanceSchedule> getSchedules(
            String performanceId,
            LocalDateTime startAt,
            LocalDateTime endAt) {

        return scheduleRepository
                .findByPerformance_PerformanceIdAndStartAtBetween(
                        performanceId,
                        startAt,
                        endAt
                );
    }
}
