package com.example.Oauth;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
		httpSecurity.authorizeHttpRequests(auth -> auth
//                .requestMatchers(HttpMethod.GET, "/blogs").permitAll()
				.requestMatchers(HttpMethod.POST, "/blogs").authenticated()
//                .requestMatchers("/swagger-ui/index.html").permitAll()
                .anyRequest().permitAll()                           
            )
            .oauth2Login(oauth -> oauth
                .defaultSuccessUrl("/blogs", true)
            )
            .oauth2ResourceServer(oauth2 -> oauth2.jwt())
            .csrf(csrf -> csrf.disable());
			return httpSecurity.build();
	}
}
