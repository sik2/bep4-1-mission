package com.back.boundedContext.post.app;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.app.MemberFacade;
import com.back.global.rsData.RsData;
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
public class PostFacade {
    private final PostRepository postRepository;

    private final PostWriteUseCase writeUseCase;
    private final PostCommentWriteUseCase commentWriteUseCase;

    @Transactional
    public RsData<Post> write(WritePostDTO dto) {
        return writeUseCase.write(dto);
    }

    @Transactional(readOnly = true)
    public long count() {
        return postRepository.count();
    }

    @Transactional
    public PostComment writeComment(AddCommentDTO dto) {
        return commentWriteUseCase.writeComment(dto);
    }
}
