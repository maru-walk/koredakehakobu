package com.example.app.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.app.form.RegisterForm;
import com.example.app.mapper.MemberMapper;
import com.example.app.mapper.UserMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RegisterServiceImpl implements RegisterService {

	//ログイン情報を操作するMapper
	private final UserMapper userMapper;

	//会員情報を操作するMapper
	private final MemberMapper memberMapper;

	//パスワードをハッシュ化する
	private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

	//会員登録処理
	@Override
	public boolean register(RegisterForm form) {
		//ここは後ほど埋める
		return false;

	}

}
