package com.todolist.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class UpdateScheduleResponse {
    private final String scheduleName;
    private final String scheduleContents;
    private final String name;
    private final LocalDateTime createdAt;
    private final LocalDateTime modifiedAt;

    public UpdateScheduleResponse(String scheduleName, String scheduleContents, String name, LocalDateTime createdAt, LocalDateTime modifiedAt) {
        this.scheduleName = scheduleName;
        this.scheduleContents = scheduleContents;
        this.name = name;
        this.createdAt = createdAt;
        this.modifiedAt = modifiedAt;
    }
}
