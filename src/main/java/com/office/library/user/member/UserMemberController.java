package com.office.library.user.member;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/user/member")
@RequiredArgsConstructor
public class UserMemberController {
	
	final private String CLASS_NAME = "[UserMemberController]";
	final private IUserMemberService memberService;
	
//	생성자 주입
//	@Autowired
//	public UserMemberController(IUserMemberService memberService) {
//		this.memberService = memberService;
//	}
	
//	계정 생성
	
	@GetMapping("/createAccountForm")
	public String createAccountForm() {
		System.out.println(CLASS_NAME.concat("createAccountForm()"));
		
		String nextPage = "user/member/create_account_form";
		
		return nextPage;
	}
	
	@PostMapping("/createAccountConfirm")
	public String createAccountConfirm(UserMemberDto dto) {
		System.out.println(CLASS_NAME.concat("createAccountConfirm()"));
		
		String nextPage = "user/member/create_account_ok";
		
		int result = memberService.createAccountConfirm(dto);
		
		if (result <= IUserMemberService.USER_ACCOUNT_FALL) {
			nextPage = "user/member/create_account_ng";
		}
		
		return nextPage;
	}
	
	@GetMapping("loginForm")
	public String loginForm(UserMemberDto dto) {
		System.out.println(CLASS_NAME.concat("loginForm()"));
		
		String nextPage = "/user/member/login_form";
		
		return nextPage;
		
		
	}
	
	@PostMapping("loginConfirm")
	public String loginConfirm(UserMemberDto dto, HttpSession session) {
		System.out.println(CLASS_NAME.concat("loginConfirm()"));
		
		String nextPage = "/user/member/login_ok";
		
		String selectedUserMemberId = 
				memberService.loginConfire(dto);
		
		if (selectedUserMemberId == null) {
			nextPage = "/user/member/login_ng";
		} else {
			session.setAttribute("signInedUserMemberId", selectedUserMemberId);
			session.setMaxInactiveInterval(60*20);
		}
		
		return nextPage;
	}
	
	@GetMapping("/logoutConfirm")
	public String logoutConfirm(HttpSession session) {
		
		System.out.println(CLASS_NAME.concat("loginConfirm()"));
		
		String nextPage = "redirect:/";
		
//		session.invalidate();
		session.removeAttribute("signInedUserMemberId");
		
		return nextPage;
		
	}
	

}
