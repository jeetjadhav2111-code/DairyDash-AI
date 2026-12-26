
package com.dairydash.dairydash_ai.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class SecurityConfig {	
		@Bean
		public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
		http
		
		.csrf(AbstractHttpConfigurer::disable)
		.authorizeHttpRequests(
				auth -> auth
				.requestMatchers(
						"/api/v1/health",
						"/actuator/health",
						"/api/v1/health/**",
						"/actuator/health/**",
						"/api/v1/categories",
						"/api/v1/categories/**",
						"/api/v1/products",
						"/api/v1/products/**",
						"/api/v1/suppliers",
						"/api/v1/suppliers/**",
						"/error"
						
						).permitAll()
						.anyRequest()
						.authenticated()
						)
				
				.formLogin(form -> form.disable())
				.httpBasic(basic -> basic.disable());	
				
				return http.build();
	}
}