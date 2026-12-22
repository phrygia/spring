package com.cy.board.member.model.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cy.board.exception.DuplicateIdException;
import com.cy.board.member.model.dao.MemberMapper;
import com.cy.board.member.model.dto.MemberDto;
import com.cy.board.member.model.vo.Member;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberService {
	private final MemberMapper memberMapper;
	private final PasswordEncoder passwordEncoder;
	
	@Transactional
	public void insertMember(MemberDto member) {
		// id 중복 체크
		int count = memberMapper.countByMemberId(member.getMemberId());
		
		log.info("회원 정보 : {} " , member);
		
		// id 존재 
		if(count > 0) {
			throw new DuplicateIdException("이미 존재하는 아이디 입니다.");
		}
		
		// 사용자 비밀번호 해싱 
		Member m = Member.create(member.getMemberId()
							   , passwordEncoder.encode(member.getMemberPwd())
						       , member.getMemberName());
		
		memberMapper.insertMember(m);
	}

}
