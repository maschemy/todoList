package com.todolist.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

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
    @Column(nullable = false)
    private String scheduleContents;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String password;
    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;

    public Schedule(String scheduleName, String scheduleContents, String name, String password, LocalDateTime createdAt, LocalDateTime modifiedAt) {
        this.scheduleName = scheduleName;
        this.scheduleContents = scheduleContents;
        this.name = name;
        this.password = password;
        this.createdAt = createdAt;
        this.modifiedAt = modifiedAt;
    }

    public void update(String scheduleName, String scheduleContents, String name, String password, LocalDateTime createdAt, LocalDateTime modifiedAt){
        this.scheduleName = scheduleName;
        this.scheduleContents = scheduleContents;
        this.name = name;
        this.password = password;
        this.createdAt = createdAt;
        this.modifiedAt = modifiedAt;
    }
}
