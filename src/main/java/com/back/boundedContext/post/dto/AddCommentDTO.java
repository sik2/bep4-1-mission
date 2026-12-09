package com.back.boundedContext.post.dto;

import com.back.boundedContext.post.domain.Post;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record AddCommentDTO(
        @Positive
        long memberId,
        @NotNull
        Post post,
        @NotBlank
        @Size(min = 2, max = 100)
        String content
) {}
