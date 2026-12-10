package com.back;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.domain.MemberPolicy;
import com.back.boundedContext.member.out.MemberRepository;
import com.back.boundedContext.post.dto.AddCommentDTO;
import com.back.boundedContext.post.dto.WritePostDTO;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.out.PostRepository;
import com.back.boundedContext.post.app.PostFacade;
import com.back.boundedContext.post.domain.PostComment;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@Transactional
class MissionTest {

    @Autowired
    MemberRepository memberRepository;

    @Autowired
    PostRepository postRepository;

    @Autowired
    PostFacade postFacade;

    private Member member(String username) {
        return memberRepository.findByUsername(username).orElseThrow();
    }

    private Post post(long id) {
        return postRepository.findById(id).orElseThrow();
    }

    @Nested
    @DisplayName("1강 : 회원 6명 생성")
    class Lecture1 {

        @Test
        @DisplayName("회원은 6명이다")
        void memberCount() {
            assertThat(memberRepository.count()).isEqualTo(6);
        }

        @Test
        @DisplayName("username, nickname 이 순서대로 생성되고 비밀번호는 모두 1234 이다")
        void members() {
            List<Member> members = memberRepository.findAll();

            assertThat(members)
                    .extracting(Member::getId, Member::getUsername, Member::getNickname, Member::getPassword)
                    .containsExactly(
                            tuple(1L, "system", "시스템", "1234"),
                            tuple(2L, "holding", "홀딩", "1234"),
                            tuple(3L, "admin", "관리자", "1234"),
                            tuple(4L, "user1", "사용자1", "1234"),
                            tuple(5L, "user2", "사용자2", "1234"),
                            tuple(6L, "user3", "사용자3", "1234")
                    );
        }
    }

    @Nested
    @DisplayName("2강 : 글 6개 생성")
    class Lecture2 {

        @Test
        @DisplayName("글은 6개이다")
        void postCount() {
            assertThat(postRepository.count()).isEqualTo(6);
        }

        @Test
        @DisplayName("user1(4번)이 3개, user2(5번)가 2개, user3(6번)이 1개 작성했다")
        void postAuthors() {
            List<Post> posts = postRepository.findAll();

            assertThat(posts)
                    .extracting(Post::getId, p -> p.getAuthor().getUsername())
                    .containsExactly(
                            tuple(1L, "user1"),
                            tuple(2L, "user1"),
                            tuple(3L, "user1"),
                            tuple(4L, "user2"),
                            tuple(5L, "user2"),
                            tuple(6L, "user3")
                    );

            assertThat(member("user1").getId()).isEqualTo(4L);
            assertThat(member("user2").getId()).isEqualTo(5L);
            assertThat(member("user3").getId()).isEqualTo(6L);
        }
    }

    @Nested
    @DisplayName("3강 : 댓글 8개 생성")
    class Lecture3 {

        @Test
        @DisplayName("댓글은 전체 8개이다")
        void commentCount() {
            int total = postRepository.findAll().stream()
                    .mapToInt(p -> p.getComments().size())
                    .sum();

            assertThat(total).isEqualTo(8);
        }

        @Test
        @DisplayName("1번글 : user1-댓글1, user2-댓글2, user3-댓글3")
        void post1Comments() {
            assertComments(1L,
                    tuple("user1", "댓글1"),
                    tuple("user2", "댓글2"),
                    tuple("user3", "댓글3"));
        }

        @Test
        @DisplayName("2번글 : user2-댓글4, user2-댓글5")
        void post2Comments() {
            assertComments(2L,
                    tuple("user2", "댓글4"),
                    tuple("user2", "댓글5"));
        }

        @Test
        @DisplayName("3번글 : user3-댓글6, user1-댓글7")
        void post3Comments() {
            assertComments(3L,
                    tuple("user3", "댓글6"),
                    tuple("user1", "댓글7"));
        }

        @Test
        @DisplayName("4번글 : user1-댓글8")
        void post4Comments() {
            assertComments(4L, tuple("user1", "댓글8"));
        }

        @Test
        @DisplayName("5번글, 6번글에는 댓글이 없다")
        void post5And6HaveNoComments() {
            assertThat(post(5L).getComments()).isEmpty();
            assertThat(post(6L).getComments()).isEmpty();
        }

        private void assertComments(long postId, org.assertj.core.groups.Tuple... expected) {
            Post post = post(postId);

            assertThat(post.getComments())
                    .allSatisfy(c -> assertThat(c.getPost().getId()).isEqualTo(postId))
                    .extracting(c -> c.getAuthor().getUsername(), PostComment::getContent)
                    .containsExactly(expected);
        }
    }

    @Nested
    @DisplayName("4강 : 회원의 활동점수 증가 (글 3점, 댓글 1점)")
    class Lecture4 {

        @Test
        @DisplayName("ActivityScore : 글 작성 3점, 댓글 작성 1점")
        void activityScoreEnum() {
            assertThat(MemberPolicy.ActivityScore.WRITE_POST.getScore()).isEqualTo(3);
            assertThat(MemberPolicy.ActivityScore.WRITE_COMMENT.getScore()).isEqualTo(1);
        }

        @Test
        @DisplayName("글 작성 시 작성자의 활동점수가 3점 증가한다")
        void writePostIncreasesScoreBy3() {
            Member user1 = member("user1");
            int before = user1.getActivityScore();

            postFacade.write(new WritePostDTO(user1, "새 글", "새 내용"));

            assertThat(user1.getActivityScore()).isEqualTo(before + 3);
        }

        @Test
        @DisplayName("댓글 작성 시 작성자의 활동점수가 1점 증가한다")
        void writeCommentIncreasesScoreBy1() {
            Member user2 = member("user2");
            int before = user2.getActivityScore();

            postFacade.writeComment(new AddCommentDTO(user2.getId(), post(1L), "새 댓글"));

            assertThat(user2.getActivityScore()).isEqualTo(before + 1);
        }

        @Test
        @DisplayName("댓글 작성 시 댓글 작성자의 점수가 오른다")
        void commentScoreGoesToCommentAuthor() {
            Member postAuthor = member("user1"); // 1번글 작성자
            Member commenter = member("user3");
            int authorBefore = postAuthor.getActivityScore();
            int commenterBefore = commenter.getActivityScore();

            postFacade.writeComment(new AddCommentDTO(commenter.getId(), post(1L), "새 댓글"));

            assertThat(postAuthor.getActivityScore()).isEqualTo(authorBefore);
            assertThat(commenter.getActivityScore()).isEqualTo(commenterBefore + 1);
        }

        @Test
        @DisplayName("초기 데이터 기준 활동점수 : user1=12, user2=9, user3=5, 나머지=0")
        void initDataActivityScores() {
            // user1 : 글 3개(9) + 댓글1,7,8(3) = 12
            // user2 : 글 2개(6) + 댓글2,4,5(3) = 9
            // user3 : 글 1개(3) + 댓글3,6(2)   = 5
            assertThat(memberRepository.findAll())
                    .extracting(Member::getUsername, Member::getActivityScore)
                    .containsExactly(
                            tuple("system", 0),
                            tuple("holding", 0),
                            tuple("admin", 0),
                            tuple("user1", 12),
                            tuple("user2", 9),
                            tuple("user3", 5)
                    );
        }
    }
}
