package com.Platform.Blogging.comment;

import com.Platform.Blogging.common.PaginatedResponse;
import com.Platform.Blogging.post.Post;
import com.Platform.Blogging.post.PostNotFoundException;
import com.Platform.Blogging.post.PostRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final CommentMapper commentMapper;

    public CommentService(CommentRepository commentRepository ,PostRepository postRepository ,CommentMapper commentMapper){
        this.commentRepository = commentRepository;
        this.postRepository =postRepository;
        this.commentMapper =commentMapper;
    }

    @Transactional(readOnly = true)
    public CommentsResponse getComment( Long id){
         return commentMapper.toDTO(this.getCommentOrThrow(id)) ;
    }

    @Transactional
    public CommentsResponse createComment(CommentRequest request , Long postId){
         Post post =  this.postRepository.findById(postId).orElseThrow(()-> new PostNotFoundException("Post with id "+ postId +" are not found"));
         Comment saveComment  = new Comment(request.author(), request.content());
         post.addComment(saveComment);
         return  commentMapper.toDTO(commentRepository.save(saveComment));
    }
    @Transactional(readOnly = true)
    public PaginatedResponse<CommentsResponse> getAllCommentByPostId(Long postId, Pageable pageable ){
       Optional<Post> p = postRepository.findById(postId);
       if(p.isEmpty())  return  PaginatedResponse.from( Page.empty());
        Page<Comment> listComment = commentRepository.findAllByPost_Id(postId,pageable);
        return PaginatedResponse.from(listComment.map(commentMapper::toDTO));
    }
    public void deleteCommentOfPost(Long commentId , Long postId){
        Post post =  this.postRepository.findById(postId).orElseThrow(()-> new PostNotFoundException("Post with id "+ postId +" are not found"));
        Comment comment = getCommentOrThrow(commentId);
        Optional<Comment> isBelong = Optional.of(this.commentRepository.findAllByIdAndPost_Id(commentId, postId).orElseThrow(() -> new PostNotFoundException(" Comment with id "+commentId+" are not belong to Post with id " + postId )));
        commentRepository.delete(comment);
    }

    private Comment getCommentOrThrow( Long id){
        return this.commentRepository.findById(id).orElseThrow(()->new CommentNotFoundException("Comment with id "+id+" are not found"));
    }

}
