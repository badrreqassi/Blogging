package com.Platform.Blogging.comment;

import com.Platform.Blogging.post.Post;
import com.Platform.Blogging.post.PostNotFoundException;
import com.Platform.Blogging.post.PostRepository;
import com.Platform.Blogging.post.PostService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    // create Comment of post
    @Transactional
    public CommentsResponse CreateCommentPost(CommentRequest request , Long postId){
         Post post =  this.postRepository.findById(postId).orElseThrow(()-> new PostNotFoundException("Post with id "+ postId +" are not found"));
         Comment saveComment  = new Comment(request.author(), request.content());
         post.addComment(saveComment);
         postRepository.save(post);
         Comment postComment =  commentRepository.findCommentByPost_Id(postId);
         return  commentMapper.toDTO(postComment);
    }
}
