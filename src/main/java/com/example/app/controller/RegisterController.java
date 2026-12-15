package com.example.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.app.form.RegisterForm;
import com.example.app.service.RegisterService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
public class RegisterController {
	private final RegisterService registerService;
	
	//会員登録画面を表示する
	@GetMapping("/register")
	public String showRegisterForm(Model model) {
		//空のRegisterFormを生成する
	RegisterForm form = new RegisterForm();
	
	//RegisterFormを画面に渡す
	model.addAttribute("RegisterForm",form);
	}
	//会員登録画面を表示する
	return "register";

}
