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
		//ログインIDの入力チェック
		if(form.getLoginId() == null
				
				|| form.getLoginId().isBlank()) {
			return false;
			
		}
		
		//パスワードの入力チェック
		if(form.getLoginPass()==null
				
				||form.getLoginPass().isBlank()) {
			return false;
		}
		
		
		//確認用パスワードの入力チェック
		if(form.getReLoginPass() == null
				|| form.getReLoginPass().isBlank()) {
			return false;
		}
//氏名のチェック
		if(form.getName() == null
				|| form.getName().isBlank()) {
			return false;
	}
		
		//住所のチェック
		if(form.getAddress()==null
				|| form.getAddress().isBlank()) {
			return false;
		}
		//メールアドレスの入力チェック
		if(form.getEmail()==null
				|| form.getEmail().isBlank()) {
			return false;
		}
		//ここから
		//パスワードの一致チェック
		if(!form.getLoginPass().)
				
	}
}
