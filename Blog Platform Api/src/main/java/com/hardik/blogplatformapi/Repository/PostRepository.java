package com.hardik.blogplatformapi.Repository;

import com.hardik.blogplatformapi.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    @Query("SELECT p FROM Post p WHERE " +
            "LOWER(p.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "Lower(p.content) LIKE LOWER(CONCAT('%' , :keyword, '%'))")

    List<Post> findByTitleContaining(String keyword);
}
