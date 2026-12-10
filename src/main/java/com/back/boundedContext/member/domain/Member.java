package com.back.boundedContext.member.domain;

import com.back.boundedContext.member.dto.JoinMemberDTO;
import com.back.global.entity.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "MEMBER_MEMBER")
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

    public void increaseActivityScore(MemberPolicy.ActivityScore type) {
        activityScore += type.getScore();
    }
}