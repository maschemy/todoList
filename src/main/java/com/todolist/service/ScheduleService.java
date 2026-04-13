package com.todolist.service;

import com.todolist.dto.CreateScheduleRequest;
import com.todolist.dto.CreateScheduleResponse;
import com.todolist.entity.Schedule;
import com.todolist.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
}
