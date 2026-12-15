package com.example.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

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
	model.addAttribute("registerForm",form);
	
	//会員登録画面を表示する
	return "register";
	}
	
	//会員登録を実行する
	@PostMapping("/register")
	public String register(
			@ModelAttribute("registerForm")RegisterForm form,
			Model model) {
			
		//serviceを呼び出して会員登録を行う
		boolean result = registerService.register(form);
		//会員登録に成功した場合
		if(result) {
			return"redirect:/login";
		}
		//パスワードの入力内容を消去する
		form.setLoginPass("");
		form.setReLoginPass("");
		
		//エラーメッセージを画面に渡す
		model.addAttribute("errorMessage","登録できませんでした。入力内容をご確認ください。");
		
		//会員登録画面を再表示する
		return "register";
		
		
	}
	

}
