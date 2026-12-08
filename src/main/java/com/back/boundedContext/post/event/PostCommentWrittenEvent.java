package com.back.boundedContext.post.event;

public record PostCommentWrittenEvent(long authorId, long postId, long commentId) {
}
