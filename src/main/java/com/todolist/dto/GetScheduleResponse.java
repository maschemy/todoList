package com.todolist.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class GetScheduleResponse {
    private final Long id;
    private final String scheduleName;
    private final String scheduleContents;
    private final String name;
    private final LocalDateTime createdAt;
    private final LocalDateTime modifiedAt;

    public GetScheduleResponse(Long id, String scheduleName, String scheduleContents, String name, LocalDateTime createdAt, LocalDateTime modifiedAt) {
        this.id = id;
        this.scheduleName = scheduleName;
        this.scheduleContents = scheduleContents;
        this.name = name;
        this.createdAt = createdAt;
        this.modifiedAt = modifiedAt;
    }
}
