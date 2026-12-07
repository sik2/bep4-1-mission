package com.back.global.initData;

import com.back.domain.member.entity.Member;
import com.back.domain.member.service.MemberService;
import com.back.domain.post.post.entity.Post;
import com.back.domain.post.post.service.PostService;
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

        Post post1 = postService.write(new Post("title1", "content1",user1));
        Post post2 = postService.write(new Post("title2", "content2",user1));
        Post post3 = postService.write(new Post("title3", "content3",user1));

        Post post4 = postService.write(new Post("title4", "content4",user2));
        postService.write(new Post("title5", "content5",user2));

        postService.write(new Post("title6", "content6",user3));

        post1.addComment(user1, "댓글1");
        post1.addComment(user2, "댓글2");
        post1.addComment(user3, "댓글3");
        post2.addComment(user2, "댓글4");
        post2.addComment(user2, "댓글5");

        post3.addComment(user3, "댓글6");
        post3.addComment(user1, "댓글7");
        post4.addComment(user1, "댓글8");

    }
}
