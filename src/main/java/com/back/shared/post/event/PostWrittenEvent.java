package com.back.shared.post.event;

public record PostWrittenEvent(long authorId, long postId) { }
