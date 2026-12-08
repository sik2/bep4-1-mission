package com.back.boundedContext.member.event;

import com.back.boundedContext.member.service.MemberService;
import com.back.boundedContext.member.type.ActivityScore;
import com.back.boundedContext.post.event.PostCommentWrittenEvent;
import com.back.boundedContext.post.event.PostWrittenEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MemberEventListener {
    private final MemberService memberService;

    @EventListener
    public void handle(PostWrittenEvent event) {
        memberService.increaseActivityScore(event.authorId(), ActivityScore.WRITE_POST);
    }

    @EventListener
    public void handle(PostCommentWrittenEvent event) {
        memberService.increaseActivityScore(event.authorId(), ActivityScore.WRITE_COMMENT);
    }
}
