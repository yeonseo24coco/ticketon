
package kr.co.ticketon.schedule.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import kr.co.ticketon.schedule.entity.PerformanceSchedule;
import kr.co.ticketon.schedule.service.ScheduleService;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/performances")
public class ScheduleController {

    private final ScheduleService scheduleService;

    @GetMapping("/{performanceId}/schedules")
    public List<ScheduleResponse> getSchedules(
            @PathVariable String performanceId,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime startAt,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime endAt) {

        return scheduleService
                .getSchedules(performanceId, startAt, endAt)
                .stream()
                .map(ScheduleResponse::from)
                .toList();
    }

    public record ScheduleResponse(
            Long scheduleId,
            LocalDateTime startAt,
            LocalDateTime endAt,
            String status) {

        public static ScheduleResponse from(PerformanceSchedule schedule) {
            return new ScheduleResponse(
                    schedule.getScheduleId(),
                    schedule.getStartAt(),
                    schedule.getEndAt(),
                    schedule.getStatus()
            );
        }
    }
}
