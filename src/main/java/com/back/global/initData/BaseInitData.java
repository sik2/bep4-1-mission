package com.back.global.initData;

import com.back.boundedContext.member.dto.JoinMemberDTO;
import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.app.MemberFacade;
import com.back.boundedContext.post.dto.AddCommentDTO;
import com.back.boundedContext.post.dto.WritePostDTO;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.app.PostFacade;
import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class BaseInitData {

    @Autowired
    @Lazy
    private BaseInitData self;

    private final MemberFacade memberFacade;
    private final PostFacade postFacade;

    @Bean
    ApplicationRunner baseInitDataApplicationRunner() {
        return args -> {
            self.createMember();
            self.createPost();
        };
    }

    @Transactional
    public void createMember() {
        if (memberFacade.count() > 0) return;

        memberFacade.join(new JoinMemberDTO("system", "시스템", "1234"));
        memberFacade.join(new JoinMemberDTO("holding", "홀딩", "1234"));
        memberFacade.join(new JoinMemberDTO("admin", "관리자", "1234"));
        memberFacade.join(new JoinMemberDTO("user1", "사용자1", "1234"));
        memberFacade.join(new JoinMemberDTO("user2", "사용자2", "1234"));
        memberFacade.join(new JoinMemberDTO("user3", "사용자3", "1234"));
    }

    @Transactional
    public void createPost() {
        if (postFacade.count() > 0) return;
        Member user1 = memberFacade.findByUsername("user1").get();
        Member user2 = memberFacade.findByUsername("user2").get();
        Member user3 = memberFacade.findByUsername("user3").get();


        RsData<Post> post1RsData = postFacade.write(new WritePostDTO(user1, "title1", "content1"));
        log.info("post1RsData:{}", post1RsData.getMsg());

        Post post1 = post1RsData.getData();
        Post post2 = postFacade.write(new WritePostDTO(user1, "title2", "content2")).getData();
        Post post3 = postFacade.write(new WritePostDTO(user1, "title3", "content3")).getData();
        Post post4 = postFacade.write(new WritePostDTO(user2, "title4", "content4")).getData();

        postFacade.write(new WritePostDTO(user2, "title5", "content5"));
        postFacade.write(new WritePostDTO(user3, "title6", "content6"));

        postFacade.writeComment(new AddCommentDTO(user1.getId(), post1, "댓글1"));
        postFacade.writeComment(new AddCommentDTO(user2.getId(), post1, "댓글2"));
        postFacade.writeComment(new AddCommentDTO(user3.getId(), post1, "댓글3"));
        postFacade.writeComment(new AddCommentDTO(user2.getId(), post2, "댓글4"));
        postFacade.writeComment(new AddCommentDTO(user2.getId(), post2, "댓글5"));

        postFacade.writeComment(new AddCommentDTO(user3.getId(), post3, "댓글6"));
        postFacade.writeComment(new AddCommentDTO(user1.getId(), post3, "댓글7"));
        postFacade.writeComment(new AddCommentDTO(user1.getId(), post4, "댓글8"));
    }
}
