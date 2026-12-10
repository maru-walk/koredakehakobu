package com.example.app.form;

import lombok.Data;

@Data
public class RegisterForm {

	//ログインID
	private String loginId;
	//パスワード
	private String loginPass;
	//確認用パスワード
	private String reLoginPass;
	//氏名
	private String name;
	//住所
	private String address;
	//メールアドレス
	private String email;
	
}
