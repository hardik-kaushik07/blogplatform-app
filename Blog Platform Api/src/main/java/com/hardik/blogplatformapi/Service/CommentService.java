package com.hardik.blogplatformapi.Service;

import com.hardik.blogplatformapi.Model.Comment;
import com.hardik.blogplatformapi.Model.Post;
import com.hardik.blogplatformapi.Model.Users;
import com.hardik.blogplatformapi.Repository.CommentRepository;
import com.hardik.blogplatformapi.Repository.PostRepository;
import com.hardik.blogplatformapi.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CommentService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private CommentRepository commentRepository;

    public Comment doComment(Long blogId, Comment comment, Authentication auth) {
        String username = auth.getName();
        Users user = userRepository.findByUsername(username);

        if(user == null){
            throw new UsernameNotFoundException("User Not Found");
        }

        Post post = postRepository.findById(blogId).orElse(null);
        if(post==null){
            throw new RuntimeException("Post Not Found");
        }
        comment.setUser(user);
        comment.setPost(post);

        return commentRepository.save(comment);
    }

    public void delete(Long id, Authentication auth) {

        String username = auth.getName();
        Users user = userRepository.findByUsername(username);

        if(user == null){
            throw new UsernameNotFoundException("User Not Found");
        }

        Comment comment = commentRepository.findById(id).orElseThrow(()-> new RuntimeException("No Comment Found"));

        if (!comment.getUser().getId().equals(user.getId()) &&
                !user.getRole().equals("ROLE_ADMIN")) {
            throw new RuntimeException("Not allowed");
        }

        commentRepository.delete(comment);
    }
}
