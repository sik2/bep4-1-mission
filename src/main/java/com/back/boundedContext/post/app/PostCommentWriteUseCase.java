package com.back.boundedContext.post.app;

import com.back.boundedContext.member.app.MemberFacade;
import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostComment;
import com.back.boundedContext.post.dto.AddCommentDTO;
import com.back.boundedContext.post.out.PostRepository;
import com.back.shared.post.event.PostCommentWrittenEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostCommentWriteUseCase {
    private final PostRepository postRepository;
    private final ApplicationEventPublisher eventPublisher;

    private final MemberFacade memberFacade;

    public PostComment writeComment(AddCommentDTO dto) {
        Post post = dto.post();
        Member author = memberFacade.findById(dto.memberId())
                .orElseThrow(() -> new IllegalArgumentException("not found member"));
        PostComment newComment = post.addComment(author, dto.content());

        postRepository.flush();

        eventPublisher.publishEvent(new PostCommentWrittenEvent(dto.memberId(), post.getId(), newComment.getId()));
        return newComment;
    }
}
