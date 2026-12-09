package com.back.boundedContext.member.in;

import com.back.boundedContext.member.app.MemberFacade;
import com.back.boundedContext.member.domain.ActivityScore;
import com.back.shared.post.event.PostCommentWrittenEvent;
import com.back.shared.post.event.PostWrittenEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MemberEventListener {
    private final MemberFacade memberFacade;

    @EventListener
    public void handle(PostWrittenEvent event) {
        memberFacade.increaseActivityScore(event.authorId(), ActivityScore.WRITE_POST);
    }

    @EventListener
    public void handle(PostCommentWrittenEvent event) {
        memberFacade.increaseActivityScore(event.authorId(), ActivityScore.WRITE_COMMENT);
    }
}
