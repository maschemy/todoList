package com.todolist.service;

import com.todolist.dto.CreateCommentRequest;
import com.todolist.dto.CreateCommentResponse;
import com.todolist.entity.Comment;
import com.todolist.repository.CommentRepository;
import com.todolist.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final ScheduleRepository scheduleRepository;

    @Transactional
    public CreateCommentResponse save(Long scheduleId, CreateCommentRequest request) {
        if(!scheduleRepository.existsById(scheduleId)){
            throw new IllegalStateException("해당 일정이 존재하지 않습니다.");
        }

        long count = commentRepository.countByScheduleId(scheduleId);
        if(count > 9){
            throw new IllegalStateException("댓글은 10까지만 작성 가능합니다.");
        }
        Comment comment = new Comment(
                request.getCommentContents(),
                request.getCommentAuthor(),
                request.getPassword(),
                scheduleId
        );

        Comment savedComment = commentRepository.save(comment);

        return new CreateCommentResponse(
                savedComment.getId(),
                savedComment.getCommentContents(),
                savedComment.getCommentAuthor(),
                savedComment.getScheduleId()
        );
    }
}
