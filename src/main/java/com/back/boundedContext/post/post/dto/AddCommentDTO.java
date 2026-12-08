package com.back.boundedContext.post.post.dto;

import com.back.boundedContext.member.entity.Member;
import com.back.boundedContext.post.post.entity.Post;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AddCommentDTO(
        @NotBlank
        Member author,
        @NotBlank
        Post post,
        @Size(min = 2, max = 100)
        String content
) {
    public AddCommentDTO(Member author, Post post, String content) {
        this.author = author;
        this.post = post;
        this.content = content;
    }
}
