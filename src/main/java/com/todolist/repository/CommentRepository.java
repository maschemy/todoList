package com.todolist.repository;

import com.todolist.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment,Long> {
    long countByScheduleId(Long scheduleId);
}
