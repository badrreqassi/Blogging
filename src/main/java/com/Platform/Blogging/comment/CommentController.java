package com.Platform.Blogging.comment;

import com.Platform.Blogging.common.PaginatedResponse;
import com.Platform.Blogging.post.PostRequest;
import com.Platform.Blogging.post.PostResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RequestMapping("/posts/comments")
@RestController
public class CommentController {
    private final CommentService commentService;

    public CommentController(CommentService commentService){
        this.commentService = commentService;
    }
    @PostMapping("/{id}")
    public ResponseEntity<CommentsResponse> createComment(@PathVariable() Long id, @Valid @RequestBody CommentRequest request) {
        CommentsResponse comment = this.commentService.createComment(request , id);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(comment.id())
                .toUri();
        return ResponseEntity.created(location)
                .header("X-Request-Id", UUID.randomUUID().toString()).body(comment);
    }
    @GetMapping("/{id}")
    public ResponseEntity<CommentsResponse> getComment(@PathVariable Long id) {
        CommentsResponse comment = this.commentService.getComment(id);
        return ResponseEntity.ok()
                .header("X-Request-Id", UUID.randomUUID().toString()).body(comment);
    }
    @GetMapping("{id}/all")
    public ResponseEntity<PaginatedResponse<CommentsResponse>> getAllCommentOfPost(@PathVariable() Long id,  @PageableDefault(page = 0, size = 5, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        PaginatedResponse<CommentsResponse> commentsResponse = this.commentService.getAllCommentByPostId(id,pageable);
        return ResponseEntity.ok()
                .header("X-Request-Id", UUID.randomUUID().toString()).body(commentsResponse);
    }
    @DeleteMapping("{id}/post/{postId}")
    public ResponseEntity<PaginatedResponse<CommentsResponse>> getAllPost(@PathVariable() Long id,  @PathVariable() Long postId) {
       this.commentService.deleteCommentOfPost(id,postId);
        return ResponseEntity.noContent().build();
    }
}
