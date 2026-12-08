package com.back.boundedContext.post.post.repository;

import com.back.boundedContext.post.post.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {

}
