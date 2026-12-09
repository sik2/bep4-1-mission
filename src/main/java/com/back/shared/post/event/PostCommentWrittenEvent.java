package com.back.shared.post.event;

public record PostCommentWrittenEvent(long authorId, long postId, long commentId) {
}
