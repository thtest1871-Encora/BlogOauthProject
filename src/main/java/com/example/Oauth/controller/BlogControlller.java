package com.example.Oauth.controller;

import java.util.List;
import java.util.Optional;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.Oauth.model.Blog;
import com.example.Oauth.service.BlogService;


@RestController
@RequestMapping("/blogs")
public class BlogControlller {

	@Autowired
	BlogService blogService;
	
	@GetMapping
	public List<Blog> Blogs(){
		return blogService.getBlogs();
	}
	
	@GetMapping("/{blogId}")
	public Optional<Blog> getBlogById(@PathVariable("blogId") Long blogId) {
		return blogService.getBlogById(blogId);
	}
	
	@PostMapping
	public ResponseEntity<Blog> addBlogs(@RequestBody Blog Blog) throws BadRequestException{
		return blogService.addBlog(Blog);
	}
	
	@PutMapping("/{BlogId}")
	public ResponseEntity<Blog> updateBlogs(@PathVariable("BlogId") Long BlogId, @RequestBody Blog Blog) {
		return blogService.updateBlog(BlogId, Blog);
	}
	
	@DeleteMapping("{BlogId}")
	public void deleteBlogs(@PathVariable("BlogId") Long BlogId) {
		blogService.deleteBlog(BlogId);
	}
}
