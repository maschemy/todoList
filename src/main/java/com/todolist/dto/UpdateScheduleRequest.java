package com.todolist.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class UpdateScheduleRequest {
    private String scheduleName;
    private String name;
    private String password;
}
