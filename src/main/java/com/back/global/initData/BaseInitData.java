package com.back.global.initData;

import com.back.boundedContext.member.entity.Member;
import com.back.boundedContext.member.service.MemberService;
import com.back.boundedContext.post.post.dto.AddCommentDTO;
import com.back.boundedContext.post.post.dto.WritePostDTO;
import com.back.boundedContext.post.post.entity.Post;
import com.back.boundedContext.post.post.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.transaction.annotation.Transactional;

@Configuration
@RequiredArgsConstructor
public class BaseInitData {

    @Autowired
    @Lazy
    private BaseInitData self;

    private final MemberService memberService;
    private final PostService postService;

    @Bean
    ApplicationRunner baseInitDataApplicationRunner() {
        return args -> {
            self.createMember();
            self.createPost();
        };
    }

    @Transactional
    public void createMember() {
        if (memberService.count() > 0) return;

        memberService.join(new Member("system", "시스템", "1234"));
        memberService.join(new Member("holding", "홀딩", "1234"));
        memberService.join(new Member("admin", "관리자", "1234"));
        memberService.join(new Member("user1", "사용자1", "1234"));
        memberService.join(new Member("user2", "사용자2", "1234"));
        memberService.join(new Member("user3", "사용자3", "1234"));
    }

    @Transactional
    public void createPost() {
        if (postService.count() > 0) return;
        Member user1 = memberService.findByUsername("user1").get();
        Member user2 = memberService.findByUsername("user2").get();
        Member user3 = memberService.findByUsername("user3").get();


        Post post1 = postService.write(new WritePostDTO(user1, "title1", "content1"));
        Post post2 = postService.write(new WritePostDTO(user1, "title2", "content2"));
        Post post3 = postService.write(new WritePostDTO(user1, "title3", "content3"));
        Post post4 = postService.write(new WritePostDTO(user2, "title4", "content4"));

        postService.write(new WritePostDTO(user2, "title5", "content5"));
        postService.write(new WritePostDTO(user3, "title6", "content6"));

        postService.writeComment(new AddCommentDTO(user1, post1, "댓글1"));
        postService.writeComment(new AddCommentDTO(user2, post1, "댓글2"));
        postService.writeComment(new AddCommentDTO(user3, post1, "댓글3"));
        postService.writeComment(new AddCommentDTO(user2, post2, "댓글4"));
        postService.writeComment(new AddCommentDTO(user2, post2, "댓글5"));

        postService.writeComment(new AddCommentDTO(user3, post3, "댓글6"));
        postService.writeComment(new AddCommentDTO(user1, post3, "댓글7"));
        postService.writeComment(new AddCommentDTO(user1, post4, "댓글8"));
    }
}
