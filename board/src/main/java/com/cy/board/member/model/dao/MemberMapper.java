package com.cy.board.member.model.dao;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.cy.board.member.model.vo.Member;

@Mapper
public interface MemberMapper {
	
	@Insert("INSERT INTO SEMI_MEMBER(MEMBER_ID, MEMBER_PWD, MEMBER_NAME, ROLE) VALUES(#{memberId}, #{memberPwd}, #{memberName}, #{role})")
	int insertMember(Member member);
	
	@Select("SELECT COUNT(*) FROM SEMI_MEMBER WHERE MEMBER_ID = #{memberId} AND STATUS = 'N'")
	int countByMemberId(String memberId);
}
