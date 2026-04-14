package com.todolist.dto;

import lombok.Getter;

@Getter
public class CommentResponse {
    private final Long id;
    private final String commentContents;
    private final String commentAuthor;

    public CommentResponse(Long id, String commentContents, String commentAuthor) {
        this.id = id;
        this.commentContents = commentContents;
        this.commentAuthor = commentAuthor;
    }
}
