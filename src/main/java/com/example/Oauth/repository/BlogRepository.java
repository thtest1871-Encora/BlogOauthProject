package com.example.Oauth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Oauth.model.Blog;

@Repository
public interface BlogRepository extends JpaRepository<Blog, Long>{

}
