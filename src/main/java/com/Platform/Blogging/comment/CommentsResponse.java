package com.Platform.Blogging.comment;

import java.time.Instant;

public record CommentsResponse(Long id, String author,String content ,Long postId , Instant createdAt , Instant updatedAt) { }
