package com.office.library.admin.member;

import java.nio.channels.SeekableByteChannel;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/admin/member")
@RequiredArgsConstructor
public class AdminMemberController {
	
	final private String CLASS_NAME = "[AdminMemberController] ";
	
	final private IAdminMemberService adminMemberService;
	
//	@Autowired
//	public AdminMemberController(IAdminMemberService iadminMemberService) {
//		this.adminMemberService = iadminMemberService;
//	}
	

//	@RequestMapping("/createAccountForm")
	@GetMapping("/createAccountForm")
	public String createAccountForm() {
		
		System.out.println(CLASS_NAME.concat("createAccountForm()"));
		
		String nextPage = "admin/member/create_account_form";
		
		return nextPage;
	}
	
	
//	@RequestMapping(value="/createAccountConfirm", method=RequestMethod.POST)
	@PostMapping("/createAccountConfirm")
	public String createAccountConfirm(AdminMemberDto dto) {
		
		System.out.println(CLASS_NAME.concat("createAccountConfirm()"));
		
		String nextPage = "admin/member/create_account_ok";
		
		int result = adminMemberService.createAccountConfirm(dto);
		
		if (result != AdminMemberService.CRATE_ADMIN_ACCOUNT_SUCCESS)
			
			nextPage = "admin/member/create_account_ng";
		
		
		return nextPage;
	}
//	로그인 양식
	@GetMapping("loginForm")
	public String loginForm() {
		
		System.out.println(CLASS_NAME.concat("loginForm()"));
		
		String nextPage =  "admin/member/login_form";
		
		return nextPage;
	}
	
	@PostMapping("loginConfirm")
	public String loginConfirm(AdminMemberDto dto, HttpSession session) {
		
		System.out.println(CLASS_NAME.concat("loginConfirm()"));
		
		String nextPage = "admin/member/login_ok";
		
		String a_m_id = adminMemberService.loginConfirm(dto);
		
		if (a_m_id == null) {
			
			nextPage = "admin/member/login_ng";
		} else {
			
			session.setAttribute("signInedAdminMemberId", a_m_id);
			session.setMaxInactiveInterval(120 * 30);
		}
		
		return nextPage;
	}
	
	@GetMapping("logoutConfirm")
	public String logoutConfirm(HttpSession session) {
		
		System.out.println(CLASS_NAME.concat("logoutConfirm()"));
		
		String nextPage = "redirect:/admin";
		
//		session.invalidate();
		session.removeAttribute("signInedAdminMemberId");
		
		return nextPage;
	}
	/*
	Model 사용
	@GetMapping("listupAdmin")
	public String listupAdmin(Model model) {
		
		System.out.println(CLASS_NAME.concat("listupAdmin()"));
		
		String nextPage = "admin/member/listup_admins";
		
		List<AdminMemberDto> adminMemberDtos = adminMemberService.listupAdmin();
		
		model.addAttribute("adminMemberDtos", adminMemberDtos);
		
		return nextPage;
	} 
	*/
	
//	ModelAndView 사용
//	Model : 서버에서 클라이언트로 데이터만 전송할 때
//	ModelAndView : 서버에서 클라이언트로 데이터와 뷰까지 담당할 때
	@GetMapping("listupAdmin")
	public ModelAndView listupAdmin(HttpSession session) {
		
		System.out.println(CLASS_NAME.concat("listupAdmin()"));
		
		String nextPage = "admin/member/listup_admins";
		
		ModelAndView modelAndView = new ModelAndView();
		
		Object object = session.getAttribute("signInedAdminMemberId");
		
		if (object == null) {
			modelAndView.setViewName("redirect:/admin/member/loginForm");
			return modelAndView;
		}
		
		List<AdminMemberDto> adminMemberDtos = adminMemberService.listupAdmin();
		
		modelAndView.setViewName(nextPage);
		modelAndView.addObject("adminMemberDtos", adminMemberDtos);		
		
		
		return modelAndView;
	}
	
	@GetMapping("setAdminApproval")
	public String setAdminApproval(
			@RequestParam("a_m_no") int a_m_no,
			HttpSession session) {
		
		System.out.println(CLASS_NAME.concat("setAdminApproval()"));
		
		String nextPage = "redirect:/admin/member/listupAdmin";
		
		Object object = session.getAttribute("signInedAdminMemberId");
		
		if (object == null) {
			nextPage = "redirect:/admin/member/loginForm";
			return nextPage;
		}
		
		adminMemberService.setAdminApproval(a_m_no);
		
		return nextPage;
	}
	
	@GetMapping("midifyAccountForm")
	public String midifyAccountForm(HttpSession session, Model model) {
		System.out.println(CLASS_NAME.concat("midifyAccountForm()"));
		
		String nextPage = "/admin/member/modify_account_form";
		
		Object object = session.getAttribute("signInedAdminMemberId");
		
		if (object == null) {
			return "redirect:/admin/member/loginForm";
		}
		
		AdminMemberDto signInedAdmintMemberDto =
				adminMemberService.midifyAccountForm(String.valueOf(object));
		
		model.addAttribute("signInedAdmintMemberDto", signInedAdmintMemberDto);
		
		return nextPage;
	}
	
	@PostMapping("modifyAccountConfirm")
	public String modifyAccountConfirm(AdminMemberDto dto) {
		
		System.out.println(CLASS_NAME.concat("modifyAccountConfirm()"));
		
		String nextPage = "admin/member/modify_account_ok";
		
		int result = adminMemberService.modifyAccountConfirm(dto);
		
		if (result <= 0) 
			nextPage = "admin/member/modify_account_ng";
		
		return nextPage;
				
	}
	
	@GetMapping("findPasswordForm")
	public String findPasswordForm() {
		
		System.out.println(CLASS_NAME.concat("findPasswordForm()"));
		
		String nextPage = "admin/member/find_password_form";
		
		return nextPage;
	}
	
	@PostMapping("/findPasswordConfirm")
	public String findPasswordConfirm(AdminMemberDto dto) {
		
		System.out.println(CLASS_NAME.concat("findPasswordForm()"));
		
		String nextPage = "admin/member/find_password_ok";
		int result = adminMemberService.findPasswordConfirm(dto);
		
		if (result <= 0) {
			nextPage = "admin/member/find_password_ng";
		}
		
		return nextPage;
		
	}
	
	
	
	
	
	
	
	
	
}
