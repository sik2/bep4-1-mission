package com.back.global.initData;

import com.back.domain.member.entity.Member;
import com.back.domain.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.transaction.annotation.Transactional;

@Configuration
@RequiredArgsConstructor
public class BaseInitData {

    @Autowired
    @Lazy
    private BaseInitData self;

    private final MemberService memberService;

    @Bean
    ApplicationRunner baseInitDataApplicationRunner() {
        return args -> {
            self.createMember();
        };
    }

    @Transactional
    public void createMember() {
        if (memberService.count() > 0) return;

        memberService.join(new Member("system", "시스템", "1234"));
        memberService.join(new Member("holding", "홀딩", "1234"));
        memberService.join(new Member("admin", "관리자", "1234"));
        memberService.join(new Member("user1", "사용자1", "1234"));
        memberService.join(new Member("user2", "사용자2", "1234"));
        memberService.join(new Member("user3", "사용자3", "1234"));
    }
}
