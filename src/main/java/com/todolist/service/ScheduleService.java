package com.todolist.service;

import com.todolist.dto.CreateScheduleRequest;
import com.todolist.dto.CreateScheduleResponse;
import com.todolist.dto.GetScheduleResponse;
import com.todolist.entity.Schedule;
import com.todolist.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleService {
    private final ScheduleRepository scheduleRepository;

    @Transactional
    public CreateScheduleResponse save(CreateScheduleRequest request) {
        Schedule schedule = new Schedule(
                request.getScheduleName(),
                request.getScheduleContents(),
                request.getName(),
                request.getPassword(),
                request.getCreatedAt(),
                request.getModifiedAt()
        );
        Schedule savedSchedule = scheduleRepository.save(schedule);

        return new CreateScheduleResponse(
                savedSchedule.getId(),
                savedSchedule.getScheduleName(),
                savedSchedule.getScheduleContents(),
                savedSchedule.getName(),
                savedSchedule.getCreatedAt(),
                savedSchedule.getModifiedAt()
        );
    }

    @Transactional
    public List<GetScheduleResponse> getAllSchedule(String name) {
        List<Schedule> schedules;

        if(name != null) {
            schedules = scheduleRepository.findAllByName(name);
        } else{
            schedules = scheduleRepository.findAll();
        }
        return schedules.stream()
                .map(schedule -> new GetScheduleResponse(
                        schedule.getId(),
                        schedule.getScheduleName(),
                        schedule.getScheduleContents(),
                        schedule.getName(),
                        schedule.getCreatedAt(),
                        schedule.getModifiedAt()
                )).toList();
    }

    @Transactional
    public GetScheduleResponse getSchedule(Long scheduleId) {
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow(
                () -> new IllegalStateException("스케쥴이 없습니다.")
        );
        return new GetScheduleResponse(
                schedule.getId(),
                schedule.getScheduleName(),
                schedule.getScheduleContents(),
                schedule.getName(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()
        );
    }
}
