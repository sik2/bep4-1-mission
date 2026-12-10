package com.back.boundedContext.member.app;

import com.back.boundedContext.member.domain.MemberPolicy;
import com.back.boundedContext.member.dto.JoinMemberDTO;
import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.out.MemberRepository;
import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MemberFacade {
    private final MemberRepository memberRepository;
    private final MemberJoinUseCase joinUseCase;
    private final MemberIncreaseActivityScoreUseCase increaseActivityScoreUseCase;
    private final MemberPolicy memberPolicy;

    @Transactional
    public RsData<Member> join(JoinMemberDTO dto) {
        return joinUseCase.join(dto);
    }

    @Transactional(readOnly = true)
    public long count() {
        return memberRepository.count();
    }

    @Transactional(readOnly = true)
    public Optional<Member> findByUsername(String name) {
        return memberRepository.findByUsername(name);
    }

    @Transactional(readOnly = true)
    public Optional<Member> findById(long id) {
        return memberRepository.findById(id);
    }

    @Transactional
    public void increaseActivityScore(long memberId, MemberPolicy.ActivityScore type) {
        increaseActivityScoreUseCase.increaseActivityScore(memberId, type);
    }



    public String getRandomSecureTip() {
        return "비밀번호의 유효기간은 %d일 입니다."
                .formatted(memberPolicy.getNeedToChangePasswordDays());
    }
}
