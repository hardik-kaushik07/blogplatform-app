package com.hardik.blogplatformapi.Repository;

import com.hardik.blogplatformapi.Model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Repository;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
}
