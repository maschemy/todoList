package com.todolist.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@Entity
@Table (name = "comments")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Comment extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 500)
    private String commentContents;

    @Column(nullable = false)
    private String commentAuthor;

    @Column(nullable = false)
    private String password;

    // scheduleId로 접근하기 위해 생성
    private Long scheduleId;

    public Comment(String commentContents, String commentAuthor, String password, Long scheduleId) {
        this.commentContents = commentContents;
        this.commentAuthor = commentAuthor;
        this.password = password;
        this.scheduleId = scheduleId;
    }
}
