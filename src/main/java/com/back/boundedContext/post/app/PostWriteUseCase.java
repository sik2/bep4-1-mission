package com.back.boundedContext.post.app;

import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.dto.WritePostDTO;
import com.back.boundedContext.post.out.PostRepository;
import com.back.shared.post.event.PostWrittenEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostWriteUseCase {
    private final PostRepository postRepository;
    private final ApplicationEventPublisher eventPublisher;

    public Post write(WritePostDTO dto) {
        Post post = new Post(dto);
        post = postRepository.save(post);
        eventPublisher.publishEvent(new PostWrittenEvent(post.getAuthor().getId(), post.getId()));
        return post;
    }
}
