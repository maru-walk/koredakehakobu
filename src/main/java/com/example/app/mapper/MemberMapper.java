package com.example.app.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.example.app.domain.Member;

@Mapper
public interface MemberMapper {
	
	//会員情報を登録する
	int insertMember(Member member);
	//ユーザーIDから会員情報を取得する
	Member selectMemberByUserId(int userId);
	

}
