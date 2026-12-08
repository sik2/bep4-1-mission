package com.back.boundedContext.member.entity;

import com.back.boundedContext.member.dto.JoinMemberDTO;
import com.back.boundedContext.member.type.ActivityScore;
import com.back.global.entity.BaseEntity;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class Member extends BaseEntity {
    private String username;
    private String nickname;
    private String password;
    private int activityScore;

    public Member(String username, String nickname, String password) {
        this.username = username;
        this.nickname = nickname;
        this.password = password;
        this.activityScore = 0;
    }

    public Member(JoinMemberDTO dto) {
        this(
                dto.username(),
                dto.nickname(),
                dto.password()
        );
    }

    public void increaseActivityScore(ActivityScore type) {
        activityScore += type.getScore();
    }
}