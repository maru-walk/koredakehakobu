package com.example.app.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.example.app.domain.User;

@Mapper
public interface UserMapper {
	//ログイン情報を登録する
	int insertUser(User user);
	
	//ログインIDからユーザー情報を取得する
	User selectUserByLoginId(String loginId);
}
