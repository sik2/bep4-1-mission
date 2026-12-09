package com.back.boundedContext.member.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ActivityScore {
    WRITE_POST(3),
    WRITE_COMMENT(1);

    private final int score;
}