package com.back.domain.post.post.service;

import com.back.domain.member.entity.Member;
import com.back.domain.member.type.ActivityScore;
import com.back.domain.post.post.dto.AddCommentDTO;
import com.back.domain.post.post.dto.WritePostDTO;
import com.back.domain.post.post.entity.Post;
import com.back.domain.post.post.repository.PostRepository;
import com.back.domain.post.postComment.entity.PostComment;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;


    @Transactional
    public Post write(WritePostDTO dto) {
        Post post = new Post(dto);
        post.getAuthor().increaseActivityScore(ActivityScore.WRITE_POST);
        return postRepository.save(post);
    }

    @Transactional(readOnly = true)
    public long count() {
        return postRepository.count();
    }

    @Transactional
    public PostComment writeComment(AddCommentDTO addCommentDTO) {
        Member author = addCommentDTO.author();
        Post post = addCommentDTO.post();
        String content = addCommentDTO.content();

        author.increaseActivityScore(ActivityScore.WRITE_COMMENT);
        return post.addComment(author, content);
    }
}
