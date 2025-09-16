package com.example.Oauth.blogProjectTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.Oauth.model.Blog;
import com.example.Oauth.repository.BlogRepository;
import com.example.Oauth.service.BlogService;

@ExtendWith(MockitoExtension.class)
class BlogServiceTest {

	@Mock
	BlogRepository blogRepository;
	
	@InjectMocks
	BlogService blogsService;
	
	Blog blog1;
	Blog blog2;
	
	@BeforeEach
	public void setup()
	{
		blog1  = new Blog();
		blog1.setId(1L);
		blog1.setAddedOn(LocalDateTime.now());
		blog1.setTopic("testing");
		blog1.setContent("tester is testing the service");
		
		
		blog2  = new Blog();
		blog2.setId(2L);
		blog2.setTopic("testing2");
		blog2.setContent("tester is testing the service2");
		blog2.setAddedOn(LocalDateTime.now());
		
	}
	
	@Test
	@DisplayName("Test getting all blogs")
	public void getBlogs()
	{
		when(blogRepository.findAll()).thenReturn(new ArrayList<>(List.of(blog1,blog2)));
		List<Blog> blogList = blogsService.getBlogs();
		
		
		assertThat(blogList).isNotNull();
		assertThat(blogList.size()).isEqualTo(2);
		assertThat(blogList.get(0).getTopic()).isEqualTo("testing");
		assertThat(blogList.get(0).getContent()).isEqualTo("tester is testing the service");
		
	}
	
	@Test
	@DisplayName("testing adding the post operation")
	public void addBlog()
	{
		
		Blog blog1 = new Blog();
		blog1.setId(1L);
		blog1.setTopic("Adding");
		blog1.setContent("Adding operation Test");
		blog1.setAddedOn(LocalDateTime.now());
		when(blogRepository.save(blog1)).thenReturn(blog1);
		
		var saved = blogsService.addBlog(blog1).getBody();
		
		assertThat(saved).isNotNull();
		assertThat(saved.getId()).isEqualTo(1L);
		assertThat(saved.getTopic()).isEqualTo("Adding");
		assertThat(saved.getContent()).isEqualTo("Adding operation Test");
		
	}
	
	@Test
	@DisplayName("testing get blog by ID operation")
	public void getByID()
	{
		when(blogRepository.findById(1l)).thenReturn(Optional.of(blog1));
		
		var foundBlog = blogsService.getBlogById(1L);
		assertThat(foundBlog).isPresent();
		assertThat(foundBlog.get().getTopic()).isEqualTo("testing");
	}
	
	@Test 
	@DisplayName("testing the delete project")
	public void deleteBlog()
	{
		Long blogId = 2L;
		
		blogsService.deleteBlog(blogId);
		
		verify(blogRepository,times(1)).deleteById(blogId);
	}

}
