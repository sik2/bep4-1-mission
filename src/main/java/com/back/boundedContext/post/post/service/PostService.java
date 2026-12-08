package com.back.boundedContext.post.post.service;

import com.back.boundedContext.member.entity.Member;
import com.back.boundedContext.member.service.MemberService;
import com.back.boundedContext.post.event.PostCommentWrittenEvent;
import com.back.boundedContext.post.event.PostWrittenEvent;
import com.back.boundedContext.post.post.dto.AddCommentDTO;
import com.back.boundedContext.post.post.dto.WritePostDTO;
import com.back.boundedContext.post.post.entity.Post;
import com.back.boundedContext.post.post.repository.PostRepository;
import com.back.boundedContext.post.postComment.entity.PostComment;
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
