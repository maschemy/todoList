package com.todolist.service;

import com.todolist.dto.*;
import com.todolist.entity.Comment;
import com.todolist.entity.Schedule;
import com.todolist.repository.CommentRepository;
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
    private final CommentRepository commentRepository;

    @Transactional
    public CreateScheduleResponse save(CreateScheduleRequest request) {
        Schedule schedule = new Schedule(
                request.getScheduleName(),
                request.getScheduleContents(),
                request.getName(),
                request.getPassword()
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

    @Transactional(readOnly = true)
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

    @Transactional(readOnly = true)
    public GetScheduleResponse getSchedule(Long scheduleId) {
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow(
                () -> new IllegalStateException("일정이 없습니다.")
        );

        List<Comment> comments = commentRepository.findAllByScheduleId(scheduleId);
        List<CommentResponse> commentResponse = comments.stream()
                .map(comment -> new CommentResponse(
                        comment.getId(),
                        comment.getCommentContents(),
                        comment.getCommentAuthor()
                )).toList();

        return new GetScheduleResponse(
                schedule.getId(),
                schedule.getScheduleName(),
                schedule.getScheduleContents(),
                schedule.getName(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt(),
                commentResponse
        );
    }

    @Transactional
    public UpdateScheduleResponse updateSchedule(Long scheduleId, UpdateScheduleRequest request) {
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow(
                () -> new IllegalStateException("일정이 없습니다.")
        );
        if(!schedule.getPassword().equals(request.getPassword())){
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }
        schedule.update(
                request.getScheduleName(),
                request.getName()
        );

        return new UpdateScheduleResponse(
                schedule.getScheduleName(),
                schedule.getScheduleContents(),
                schedule.getName(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()
        );
    }


    @Transactional
    public void delete(Long scheduleId, DeleteScheduleRequest request) {
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow(
                () -> new IllegalStateException("일정이 없습니다.")
        );
        if(!schedule.getPassword().equals(request.getPassword())){
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }

        scheduleRepository.deleteById(scheduleId);
    }
}
