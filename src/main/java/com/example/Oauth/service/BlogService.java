package com.example.Oauth.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.Oauth.model.Blog;
import com.example.Oauth.repository.BlogRepository;

@Service
public class BlogService {
	
	@Autowired
	private BlogRepository BlogRepository;
	
	public List<Blog> getBlogs(){
		return BlogRepository.findAll();
	}
	
	public Optional<Blog> getBlogById(Long id){
		return BlogRepository.findById(id);
	}
	
	public ResponseEntity<Blog> addBlog(Blog Blog) {
		Blog saved =  BlogRepository.save(Blog);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}
	
	public ResponseEntity<Blog> updateBlog(Long blogId, Blog newBlog) {
		Optional<Blog> optionalBlog = BlogRepository.findById(blogId);
		if(optionalBlog.isPresent()) {
			Blog oldBlog = BlogRepository.getById(blogId);
			oldBlog.setTopic(newBlog.getTopic());
			oldBlog.setContent(newBlog.getContent());
			return ResponseEntity.ok(oldBlog);
		}
		return ResponseEntity.notFound().build();
	}

	public void deleteBlog(Long blogId) {
		BlogRepository.deleteById(blogId);
	}
}
