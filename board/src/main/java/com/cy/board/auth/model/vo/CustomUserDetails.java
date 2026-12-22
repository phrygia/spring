package com.cy.board.auth.model.vo;

import java.sql.Date;
import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CustomUserDetails implements UserDetails {
	private String username;
	private String password;
	private String memberName;
	private Collection<? extends GrantedAuthority> authorities;
	private String status;
	private Date createDate;
	private String role;
}

/*
 * UserDetails
 * 
 * Spring Security가 사용자 정보(아이디, 암호화된 비밀번호, 권한, 계정 상태)를 
 * 표준화된 형태로 다루기 위해 제공하는 핵심 인터페이스
 * 
 * getUsername
 * getPassword
 * getAuthorities: 사용자가 가진 권한 반환 
 * */
 