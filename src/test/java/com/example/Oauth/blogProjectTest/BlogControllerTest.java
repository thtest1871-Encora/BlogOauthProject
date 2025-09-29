package com.example.Oauth.blogProjectTest;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.net.http.HttpResponse;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
//import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.Oauth.controller.BlogControlller;
import com.example.Oauth.model.Blog;
import com.example.Oauth.service.BlogService;

@WebMvcTest(BlogControlller.class)
@AutoConfigureMockMvc(addFilters = false)
class BlogControllerTest {

	@Autowired
	public MockMvc mockMvc;
	
	private Blog blog;
	
	@MockBean
	private BlogService blogService;
	
	@BeforeEach
	void setup() {
		blog = new Blog();
		blog.setId(1L);
		blog.setAddedOn(LocalDateTime.now());
		blog.setTopic("Topic 1");
		blog.setContent("Content 1");
	}
	
	@Test
	@DisplayName("get -- /Blogs GET BlogS ENDPOIINT")
	public void getBlogsEndPointTest() throws Exception {
		when(blogService.getBlogs()).thenReturn(List.of(blog));
		
		mockMvc.perform(get("/blogs"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$[0].topic").value("Topic 1"));
	}
	
	
	
	@Test
	@DisplayName("Post -- /Blogs POST Blog")
	public void addBlogEndPointTest() throws Exception {
		var myBlog = new Blog();
		myBlog.setId(3L);
		myBlog.setAddedOn(LocalDateTime.now());
		myBlog.setTopic("Topic new");
		myBlog.setContent("Content new");
		
		var jsonResponse = """
				{"topic": "Topic new", "content": "Content new"}
				""";
		
		when(blogService.addBlog(any(Blog.class))).thenReturn(ResponseEntity.status(HttpStatus.CREATED).body(myBlog));
		
		mockMvc.perform(post("/blogs")
		.contentType(MediaType.APPLICATION_JSON)
        .content(jsonResponse))
		.andExpect(status().isCreated())
		.andExpect(jsonPath("$.topic").value("Topic new"));
	}
	
	@Test
	@DisplayName("Put -- /Blogs Put Blog")
	public void updateBlogEndPointTest() throws Exception {
		
		
		var jsonResponse = """
				{"topic": "Topic new", "content": "Content new"}
				""";
		
		when(blogService.updateBlog(eq(1L), any(Blog.class))).thenReturn(ResponseEntity.ok(blog));
		
		mockMvc.perform(put("/blogs/1")
		.contentType(MediaType.APPLICATION_JSON)
        .content(jsonResponse))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$.topic").value("Topic 1"));
	}
	
	 @Test
	  @DisplayName("Delete -- /blogs delete the blog by ID")
	  public void deletById() throws Exception
	  {
		  Long deleteId = 1L;

		  mockMvc.perform(delete("/blogs/{Id}",deleteId))
		  .andExpect(status().isOk());
		  
		  
		  verify(blogService).deleteBlog(deleteId);
	  }

}
