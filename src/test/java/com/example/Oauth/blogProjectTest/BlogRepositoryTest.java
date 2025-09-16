package com.example.Oauth.blogProjectTest;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import com.example.Oauth.model.Blog;
import com.example.Oauth.repository.BlogRepository;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class BlogRepositoryTest {

	@Autowired
	private BlogRepository blogRepository;
	
	@Autowired
	private TestEntityManager testEntityManager;
	
	@Test
	@DisplayName("Integration test save blog")
	public void testSaveblog() {
		Blog blog = new Blog();
		blog.setTopic("Test Blog");
		blog.setContent("Test Blog Content");
		
		Blog saved = blogRepository.save(blog);
		assertThat(saved).isNotNull();
		assertThat(saved.getId()).isNotNull();
		assertThat(saved.getTopic()).isEqualTo("Test Blog");
	}
	
	@Test
	@DisplayName("Delete the product")
	public void deleteBlog()
	{
		Blog blog1 = new Blog();
		blog1.setTopic("testing");
		blog1.setContent("tester is testing the service");
		blog1.setAddedOn(LocalDateTime.now());
		
		Blog saved = testEntityManager.persistAndFlush(blog1);
		
		blogRepository.delete(saved);
		
		Optional<Blog> found =blogRepository.findById(saved.getId());
		
		assertThat(found).isEmpty();
		
		
	}
}
