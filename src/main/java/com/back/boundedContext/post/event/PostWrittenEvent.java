package com.back.boundedContext.post.event;

public record PostWrittenEvent(long authorId, long postId) { }
