package com.cy.board.token.model.service;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.cy.board.auth.model.vo.CustomUserDetails;
import com.cy.board.token.util.TokenUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class TokenService {
	private final TokenUtil tokenUtil;
	
	public Map<String, String> getTokens(CustomUserDetails user) {
		return Map.of("accessToken", tokenUtil.getAccessToken(user),
				      "refreshToken", tokenUtil.getRefreshToken(user));
	} 

}
