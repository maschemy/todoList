package com.todolist.dto;

import lombok.Getter;

@Getter
public class CreateCommentRequest {
    private String commentContents;
    private String commentAuthor;
    private String password;
}
