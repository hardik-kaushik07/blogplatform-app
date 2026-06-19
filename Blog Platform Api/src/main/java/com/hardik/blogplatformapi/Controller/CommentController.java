package com.hardik.blogplatformapi.Controller;

import com.hardik.blogplatformapi.Model.Comment;
import com.hardik.blogplatformapi.Repository.CommentRepository;
import com.hardik.blogplatformapi.Service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comment")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping("/comment/{id}")
    public Comment doComment(@PathVariable Long blogId, Comment comment, Authentication auth){
        return commentService.doComment(blogId, comment, auth);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id, Authentication auth){
        commentService.delete(id, auth);
        return "Delete Successfully";
    }
}
