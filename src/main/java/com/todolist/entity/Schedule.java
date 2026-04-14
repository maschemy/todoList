package com.todolist.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Entity
@Table(name = "schedules")
@NoArgsConstructor ( access = AccessLevel.PROTECTED)
public class Schedule extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String scheduleName;
    @Column(nullable = false, length = 100)
    private String scheduleContents;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String password;

    public Schedule(String scheduleName, String scheduleContents, String name, String password) {
        this.scheduleName = scheduleName;
        this.scheduleContents = scheduleContents;
        this.name = name;
        this.password = password;
    }

    public void update(String scheduleName, String name){
        this.scheduleName = scheduleName;
        this.name = name;
    }
}
