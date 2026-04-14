package com.todolist.dto;

import lombok.Getter;

@Getter
public class CreateCommentResponse {
    private final Long id;
    private final String commentContents;
    private final String commentAuthor;
    private final Long scheduleId;

    public CreateCommentResponse(Long id, String commentContents, String commentAuthor, Long scheduleId) {
        this.id = id;
        this.commentContents = commentContents;
        this.commentAuthor = commentAuthor;
        this.scheduleId = scheduleId;
    }
}
