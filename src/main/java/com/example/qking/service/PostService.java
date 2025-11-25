package com.example.qking.service;

import com.example.qking.entity.Post;
import com.example.qking.mapper.PostMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PostService {
    
    @Autowired
    private PostMapper postMapper;
    
    public List<Post> getAllPosts() {
        return postMapper.findAll();
    }
    
    public Post getPostById(Long id) {
        return postMapper.findById(id);
    }
    
    public void createPost(Post post) {
        post.setCreateTime(LocalDateTime.now());
        post.setUpdateTime(LocalDateTime.now());
        postMapper.insert(post);
    }
    
    public void updatePost(Post post) {
        post.setUpdateTime(LocalDateTime.now());
        postMapper.update(post);
    }
    
    public void deletePost(Long id) {
        postMapper.deleteById(id);
    }
}