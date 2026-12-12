package com.Platform.Blogging.author;

import java.time.Instant;

public record AuthorResponse(
        Long id,String name,String email , Instant createdAt,Instant updatedAt
) {
    public static AuthorResponse from( Author a){
        return new AuthorResponse(
                a.getId(),a.getName(),a.getEmail(),a.getCreatedAt(),a.getUpdatedAt()
        );
    }
}
