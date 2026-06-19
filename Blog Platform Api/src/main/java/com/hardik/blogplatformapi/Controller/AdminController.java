package com.hardik.blogplatformapi.Controller;


import com.hardik.blogplatformapi.Model.Post;
import com.hardik.blogplatformapi.Model.Users;
import com.hardik.blogplatformapi.Service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {


    @Autowired
    private AdminService adminService;

    @PostMapping("/post")
    public Post createPost(@RequestBody Post post, Authentication auth){
        return adminService.createPost(post, auth);
    }

    @DeleteMapping("/deletePost/{id}")
    public String deletePost(@PathVariable Long id) {
        adminService.deletePost(id);
        return "Post deleted by admin";
    }

    @GetMapping("/getUsers")
    public List<Users> getAllUsers() {
        return adminService.getAllUsers();
    }

    @GetMapping("/posts")
    public List<Post> getAllPosts() {
        return adminService.getAllPosts();
    }

    @DeleteMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable Long id) {
        adminService.deleteUser(id);
        return "User deleted";
    }
}
