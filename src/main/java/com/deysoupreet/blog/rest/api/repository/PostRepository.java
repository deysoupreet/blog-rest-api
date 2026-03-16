package com.deysoupreet.blog.rest.api.Repository;

import com.deysoupreet.blog.rest.api.Entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post,Long> {
}
