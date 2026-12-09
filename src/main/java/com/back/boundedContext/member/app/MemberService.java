package com.back.boundedContext.member.app;

import com.back.boundedContext.member.dto.JoinMemberDTO;
import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.out.MemberRepository;
import com.back.boundedContext.member.domain.ActivityScore;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;


    @Transactional
    public Member join(JoinMemberDTO dto) {
        Member newMember = new Member(dto);
        return memberRepository.save(newMember);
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
    public void increaseActivityScore(long memberId, ActivityScore type) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Member not found"));
        member.increaseActivityScore(type);
    }
}
