package com.back.boundedContext.post.dto;

import com.back.boundedContext.member.domain.Member;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record WritePostDTO(
        @NotBlank
        Member author,
        @Size(min = 2, max = 255)
        String title,
        @Size(min = 1, max = 255)
        String content
) {}