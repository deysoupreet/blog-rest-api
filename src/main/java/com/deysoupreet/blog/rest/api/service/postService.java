package com.deysoupreet.blog.rest.api.Service;

import com.deysoupreet.blog.rest.api.Entity.Post;
import java.util.List;

public interface postService {
    List<Post> getAllPost();
    Post getPostById (Long id);
    Post createPost (Post post);
    Post updatePost (Long id, Post post);
    void deletePost (Long id);
}

