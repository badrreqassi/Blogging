package com.Platform.Blogging.comment;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", uses = { Comment.class },
        unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface CommentMapper {
    @Mapping(target = "postId", source = "post.id")
    CommentsResponse toDTO( Comment entity);

    //Comment toEntity(CommentRequest request);

    List<CommentsResponse> toDtoList(List<Comment> users);


}
