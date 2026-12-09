package com.back.boundedContext.post.app;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.app.MemberService;
import com.back.shared.post.event.PostCommentWrittenEvent;
import com.back.shared.post.event.PostWrittenEvent;
import com.back.boundedContext.post.dto.AddCommentDTO;
import com.back.boundedContext.post.dto.WritePostDTO;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.out.PostRepository;
import com.back.boundedContext.post.domain.PostComment;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    private final ApplicationEventPublisher eventPublisher;
    private final MemberService memberService;

    @Transactional
    public Post write(WritePostDTO dto) {
        Post post = new Post(dto);
        post = postRepository.save(post);
        eventPublisher.publishEvent(new PostWrittenEvent(post.getAuthor().getId(), post.getId()));
        return post;
    }

    @Transactional(readOnly = true)
    public long count() {
        return postRepository.count();
    }

    @Transactional
    public PostComment writeComment(AddCommentDTO dto) {
        Post post = dto.post();
        Member author = memberService.findById(dto.memberId())
                .orElseThrow(() -> new IllegalArgumentException("not found member"));
        PostComment newComment = post.addComment(author, dto.content());

        postRepository.flush();

        eventPublisher.publishEvent(new PostCommentWrittenEvent(dto.memberId(), post.getId(), newComment.getId()));
        return newComment;
    }
}
