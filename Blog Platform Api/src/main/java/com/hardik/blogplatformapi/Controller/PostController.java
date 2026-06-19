package com.hardik.blogplatformapi.Controller;

import com.hardik.blogplatformapi.Model.Post;
import com.hardik.blogplatformapi.Model.Users;
import com.hardik.blogplatformapi.Service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/post")
public class PostController {

    @Autowired
    private PostService postService;

    @PostMapping("/post")
    public Post createPost(@RequestBody Post post, Authentication auth){
        return postService.createPost(post, auth);
    }

    @GetMapping("/post")
    public Page<Post> getAll(@RequestParam int page,
                             @RequestParam int size) {
        return postService.getALL(page, size);
    }

    @GetMapping("/search")
    public List<Post> search(@RequestParam String keyword) {
        return postService.search(keyword);
    }

    @PutMapping("/update/{id}")
    public Post update(@RequestBody Post post, @PathVariable Long id, Authentication auth){
        return postService.update(post, id, auth);
    }

    @PutMapping("/likes/{id}")
    public Post like(@PathVariable Long id) {
        return postService.like(id);
    }

    @DeleteMapping("/post/{id}")
    public String delete(@PathVariable Long id, Authentication auth){
        postService.delete(id, auth);
        return "Deleted Successfully";
    }
}
