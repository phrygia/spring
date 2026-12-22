package com.cy.board.auth.model.service;

import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

import com.cy.board.auth.model.dto.LoginRequestDto;
import com.cy.board.auth.model.dto.LoginResponseDto;
import com.cy.board.auth.model.vo.CustomUserDetails;
import com.cy.board.token.model.service.TokenService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {
	private final AuthenticationManager authenticationManager;
	private final TokenService tokenService;
	
	public LoginResponseDto login(LoginRequestDto lrd) {
		Authentication auth = null;
		
		try {
			// ① 확인: 이 사람 맞아?
			auth = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(lrd.getMemberId(), lrd.getMemberPwd())	
			);
		} catch (AuthenticationException e) {
			e.printStackTrace(); // 아이디 비번 일치 X
		}
		
		
		// ② 꺼내기: 확인된 회원 정보
		CustomUserDetails user = (CustomUserDetails)auth.getPrincipal();
		log.info("로그인에 성공한 회원의 아이디 : {}, 이름 : {}, 비밀번호: {}" , user.getUsername(), user.getMemberName(), user.getPassword());
		
		// ----- 로그인 성공 -----
		
		// ③ 발급: 그 회원의 토큰 만들기
		Map<String, String> tokens = tokenService.getTokens(user);

		return LoginResponseDto.builder()
							   .memberId(user.getUsername())
							   .memberName(user.getMemberName())
							   .role(user.getAuthorities().iterator().next().getAuthority()) // 이 회원의 권한 목록에서 첫 번째 권한의 이름을 꺼내라
							   .accessToken(tokens.get("accessToken"))
							   .refreshToken(tokens.get("refreshToken"))
							   .build();
							   
	}

}
