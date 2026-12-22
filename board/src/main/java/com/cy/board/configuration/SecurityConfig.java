package com.cy.board.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	
	@Bean  // 다중 필터 경로 매핑
	public SecurityFilterChain securityFilterChain(HttpSecurity http) {
		
		// JWT 기반 REST API 서버용 SecurityFilterChai 설정 - 세션을 쓰지 않고 모든 요청을 커스텀 jwtFilter로 검증하도록 구성한 코드
		return http	
					.formLogin(AbstractHttpConfigurer::disable) // 로그인 폼 끄기
					.httpBasic(AbstractHttpConfigurer::disable)
					.csrf(AbstractHttpConfigurer::disable)
					.build();
	}
	
	@Bean
	public BCryptPasswordEncoder bCryptPasswordEncoder() {
		return new BCryptPasswordEncoder();
	}
 
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) {
		return config.getAuthenticationManager();
	}
}
