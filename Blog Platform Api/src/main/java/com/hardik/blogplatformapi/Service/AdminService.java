package com.hardik.blogplatformapi.Service;

import com.hardik.blogplatformapi.Model.Post;
import com.hardik.blogplatformapi.Model.Users;
import com.hardik.blogplatformapi.Repository.PostRepository;
import com.hardik.blogplatformapi.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class AdminService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PostRepository postRepository;

    public Post createPost(Post post, Authentication auth) {

        String username = auth.getName();
        Users user = userRepository.findByUsername(username);

        if(user == null){
            throw new UsernameNotFoundException("User Not Found");
        }

        post.setUser(user);

        return postRepository.save(post);
    }

    public void deletePost(Long id) {

        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        postRepository.delete(post);
    }

        public List<Users> getAllUsers() {
            return userRepository.findAll();
        }


    public void deleteUser(Long id) {
        Users user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        userRepository.delete(user);
    }

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }
}
