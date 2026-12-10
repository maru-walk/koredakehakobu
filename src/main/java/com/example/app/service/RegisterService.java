package com.example.app.service;

import com.example.app.form.RegisterForm;

public interface RegisterService {
	
	//会員登録を行う
	boolean register(RegisterForm form);

}
