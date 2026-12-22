package com.cy.board.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.cy.board.exception.model.dto.ErrorResponse;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice // 여러 컨트롤러의 예외를 한곳에서 전역 처리하고, 반환값을 JSON 등 응답 본문(@ResponseBody)으로 내려주는 어노테이션
public class GlobalExceptionHandler {
	
	@ExceptionHandler(DuplicateIdException.class)  // 특정 예외가 발생했을 때 대신 처리할 핸들러를 지정하는 어노테이션
	public ResponseEntity<ErrorResponse> handleDuplicateId(DuplicateIdException e) {
		return ResponseEntity.status(401).body(new ErrorResponse(401, e.getMessage(), null));
	}
}
