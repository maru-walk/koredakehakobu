package com.example.app.service;

import java.nio.charset.StandardCharsets;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.app.domain.Member;
import com.example.app.domain.User;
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
	@Transactional
	public boolean register(RegisterForm form) {
		//ログインIDの入力チェック
		if (form.getLoginId() == null

				|| form.getLoginId().isBlank()) {
			return false;

		}

		//パスワードの入力チェック
		if (form.getLoginPass() == null

				|| form.getLoginPass().isBlank()) {
			return false;
		}

		//確認用パスワードの入力チェック
		if (form.getReLoginPass() == null
				|| form.getReLoginPass().isBlank()) {
			return false;
		}
		//氏名のチェック
		if (form.getName() == null
				|| form.getName().isBlank()) {
			return false;
		}

		//住所のチェック
		if (form.getAddress() == null
				|| form.getAddress().isBlank()) {
			return false;
		}
		//メールアドレスの入力チェック
		if (form.getEmail() == null
				|| form.getEmail().isBlank()) {
			return false;
		}

		//ログインIDの文字数チェック
		if (form.getLoginId().length() > 50) {
			return false;
		}

		//氏名の文字数チェック
		if (form.getName().length() > 50) {
			return false;
		}

		//住所の文字数チェック
		if (form.getAddress().length() > 255) {
			return false;
		}
		//メールアドレスの文字数チェック
		if (form.getEmail().length() > 255) {
			return false;
		}

		//パスワードの一致チェック
		if (!form.getLoginPass().equals(form.getReLoginPass())) {
			return false;
		}

		// ログインIDの重複チェック
		if (userMapper.selectUserByLoginId(form.getLoginId()) != null) {
			return false;
		}

		//BCryptのパスワード長制限チェック
		if (form.getLoginPass().getBytes(StandardCharsets.UTF_8).length > 72) {
			return false;
		}
		//パスワードをハッシュ化する
		String hashedPassword = passwordEncoder.encode(form.getLoginPass());
		//Userオブジェクトを生成する
		User user = new User();

		//ログインIDを格納する
		user.setLoginId(form.getLoginId());

		//ハッシュ化したパスワードを格納する
		user.setLoginPass(hashedPassword);

		//usersテーブルに登録する
		int result = userMapper.insertUser(user);

		//登録結果を確認する
		if (result != 1) {
			throw new IllegalStateException("ユーザー情報の登録に失敗しました");

		}
		//自動採番されたユーザーIDを取得する
		int userId = user.getId();

		//自動採番されたユーザーIDの確認
		if (userId <= 0) {
			throw new IllegalStateException("ユーザーIDの取得に失敗しました");
		}
		//Memberオブジェクトを生成する
		Member member = new Member();

		//ユーザーIDを格納する
		member.setUserId(userId);

		//氏名を格納する
		member.setName(form.getName());

		//住所を格納する
		member.setAddress(form.getAddress());

		//メールアドレスを格納する
		member.setEmail(form.getEmail());

		//membersテーブルに登録する
		int memberResult = memberMapper.insertMember(member);

		//登録結果を確認する
		if (memberResult != 1) {
			throw new IllegalStateException("会員情報の登録に失敗しました");
		}

		return true;

	}
}
