package com.hardik.blogplatformapi.Service;

import com.hardik.blogplatformapi.Model.Post;
import com.hardik.blogplatformapi.Model.Users;
import com.hardik.blogplatformapi.Repository.PostRepository;
import com.hardik.blogplatformapi.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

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

    public Page getALL(int page, int size) {
        return postRepository.findAll(PageRequest.of(page, size));
    }

    public List<Post> search(String keyword) {
        return postRepository.findByTitleContaining(keyword);
    }

    public Post update(Post newPost, Long id, Authentication auth) {

        String username = auth.getName();
        Users user = userRepository.findByUsername(username);

        if(user == null){
            throw new UsernameNotFoundException("User Not Found");
        }

        Post post = postRepository.findById(id).orElse(null);
        if(post==null){
            throw new RuntimeException("Post Not Found");
        }

        if(!post.getUser().getId().equals(user.getId()) && !user.getRole().equals("ROLE_ADMIN")){
            throw new RuntimeException("Changes Not Allowed");
        }

        post.setTitle(newPost.getTitle());
        post.setContent(newPost.getContent());
        return postRepository.save(post);
    }

    public Post like(Long id) {

        Post post = postRepository.findById(id).orElseThrow(()-> new RuntimeException("Post Not Found"));
        post.setLikesCount(post.getLikesCount()+1);

        return postRepository.save(post);
    }

    public void delete(Long id, Authentication auth) {
        String username = auth.getName();
        Users user = userRepository.findByUsername(username);

        if(user == null){
            throw new UsernameNotFoundException("User Not Found");
        }

        Post post = postRepository.findById(id).orElse(null);
        if(post==null){
            throw new RuntimeException("Post Not Found");
        }

        if(!post.getUser().getId().equals(user.getId()) && !user.getRole().equals("ROLE_ADMIN")){
            throw new RuntimeException("Deletion Not Allowed");
        }

        postRepository.delete(post);
    }
}
