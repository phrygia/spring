package com.cy.board.member.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;

import com.cy.board.member.model.dto.MemberDto;
import com.cy.board.member.model.service.MemberService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {
	private final MemberService memberService; // 생성자 주입 받

	@PostMapping
	public ResponseEntity<Void> insertMember(@Valid @RequestBody MemberDto member) {
		
		memberService.insertMember(member);
		return ResponseEntity.status(201).build();
	}
}
