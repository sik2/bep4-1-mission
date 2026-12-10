package com.back.boundedContext.member.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
public class MemberPolicy {
    private static final int PASSWORD_CHANGE_DAYS = 90;

    public Duration getNeedToChangePasswordPeriod() {
        return Duration.ofDays(PASSWORD_CHANGE_DAYS);
    }

    public int getNeedToChangePasswordDays() {
        return PASSWORD_CHANGE_DAYS;
    }

    public boolean isNeedToChangePassword(LocalDateTime lastChangeDate) {
        if (lastChangeDate == null) return true;
        return lastChangeDate.plusDays(PASSWORD_CHANGE_DAYS).isBefore(LocalDateTime.now());
    }

    @Getter
    @RequiredArgsConstructor
    public enum ActivityScore {
        WRITE_POST(3),
        WRITE_COMMENT(1);

        private final int score;
    }
}
