package com.socialmedia_platform.Dto;

import lombok.Data;

@Data

public class CreatePostRequest {
    private String title;
    private String content;
    private Long authorId;
}
