package com.back.boundedContext.member.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record JoinMemberDTO(
        @Size(min = 2, max = 50)
        String username,
        @Size(min = 2, max = 100)
        String nickname,
        @NotBlank
        String password
) {}
