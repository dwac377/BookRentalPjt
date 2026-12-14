package com.office.library.admin.member;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

/**
 * 관리자 계정 관련 HTTP 요청을 받는다. 폼에서 받은 값을 서비스에 넘기고, 결과에 따라 화면이나 이동할 주소를 반환한다.
 * <p>이 클래스의 요청 주소는 /admin/member로 시작한다. JSP의 c:url은 배포 경로(예: /library)를 앞에 붙이고, 스프링은 그 뒤의 경로와 HTTP 메서드로 담당 메서드를 선택한다.</p>
 */
@Controller
@RequestMapping("/admin/member")
public class AdminMemberController {
	
	final private String CLASS_NAME = "[AdminMemberController] ";
	
	final private AdminMemberService adminMemberService;
	
	/**
	 * 스프링이 전달한 서비스를 보관해 각 요청 처리 메서드에서 사용한다.
	 *
	 * @param adminMemberService 스프링이 생성해 주입하는 관리자 서비스
	 */
	@Autowired
	public AdminMemberController(AdminMemberService adminMemberService) {
		this.adminMemberService = adminMemberService;
	}
	

//	@RequestMapping("/createAccountForm")
	/**
	 * 가입 양식을 보여 준다. 폼 제출은 createAccountConfirm이 별도의 POST 요청으로 받는다.
	 *
	 * <p>메뉴나 로그인 화면의 회원가입 링크 → GET /admin/member/createAccountForm → create_account_form.jsp. 가입 폼의 제출은 아래 POST 매핑에서 처리한다.</p>
	 * @return 가입 양식 JSP의 뷰 이름
	 */
	@GetMapping("/createAccountForm")
	public String createAccountForm() {
		
		System.out.println(CLASS_NAME.concat("createAccountForm()"));
		
		// 뷰 리졸버가 반환 문자열 앞에 /WEB-INF/views/, 뒤에 .jsp를 붙인다. 브라우저에는 렌더링한 HTML이 전달된다.
		String nextPage = "admin/member/create_account_form";
		
		return nextPage;
	}
	
	
//	@RequestMapping(value="/createAccountConfirm", method=RequestMethod.POST)
	/**
	 * 폼의 name과 같은 DTO 속성으로 가입 정보를 받는다. 서비스 결과가 성공이면 성공 JSP를, 그 밖에는 실패 JSP를 선택한다.
	 *
	 * <p>create_account_form.jsp의 action → POST /admin/member/createAccountConfirm → 결과에 따라 create_account_ok.jsp 또는 create_account_ng.jsp.</p>
	 * @param dto 스프링이 가입 폼의 name과 일치하는 setter로 값을 채운 객체
	 * @return 가입 성공 또는 실패 JSP의 뷰 이름
	 */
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
	/**
	 * 로그인 양식을 보여 준다. 아이디와 비밀번호 검사는 사용자가 양식을 제출할 때 진행한다.
	 *
	 * <p>메뉴와 가입 결과 화면의 로그인 링크 → GET /admin/member/loginForm → login_form.jsp.</p>
	 * @return 로그인 양식 JSP의 뷰 이름
	 */
	@GetMapping("loginForm")
	public String loginForm() {
		
		System.out.println(CLASS_NAME.concat("loginForm()"));
		
		String nextPage =  "admin/member/login_form";
		
		return nextPage;
	}
	
	/**
	 * 서비스에 아이디와 비밀번호 검사를 맡긴다. 성공하면 세션에 로그인 아이디를 기록하고, 실패하면 실패 화면을 선택한다.
	 *
	 * <p>login_form.jsp에서 로그인 버튼을 누르면 폼이 POST /admin/member/loginConfirm으로 제출된다. 성공하면 login_ok.jsp, 실패하면 login_ng.jsp를 렌더링한다.</p>
	 * @param dto 로그인 폼에서 받은 아이디와 비밀번호
	 * @param session 같은 브라우저의 다음 요청에서도 로그인 아이디를 꺼낼 수 있는 세션
	 * @return 인증 결과에 따라 선택한 성공 또는 실패 JSP의 뷰 이름
	 */
	@PostMapping("loginConfirm")
	public String loginConfirm(AdminMemberDto dto, HttpSession session) {
		
		System.out.println(CLASS_NAME.concat("loginConfirm()"));
		
		String nextPage = "admin/member/login_ok";
		
		String a_m_id = adminMemberService.loginConfirm(dto);
		
		if (a_m_id == null) {
			
			nextPage = "admin/member/login_ng";
		} else {
			
			// 서블릿 세션에 이름과 값을 저장한다. nav.jsp는 같은 이름으로 아이디를 읽어 표시할 메뉴를 결정한다.
			session.setAttribute("signInedAdminMemberId", a_m_id);
			// 단위는 초다. 120 × 30은 3,600초이므로 마지막 요청 이후 한 시간 동안 활동이 없으면 세션이 만료된다.
			session.setMaxInactiveInterval(120 * 30);
		}
		
		return nextPage;
	}
	
	/**
	 * 현재 세션을 무효화하고 관리자 홈으로 리다이렉트한다. 브라우저는 새 요청으로 홈을 연다.
	 *
	 * <p>메뉴 또는 login_ok.jsp의 로그아웃 링크 → GET /admin/member/logoutConfirm → 세션 종료 → 브라우저가 GET /admin으로 관리자 홈을 다시 요청한다.</p>
	 * @param session 무효화할 현재 세션
	 * @return 관리자 홈을 다시 요청하도록 하는 리다이렉트 문자열
	 */
	@GetMapping("logoutConfirm")
	public String logoutConfirm(HttpSession session) {
		
		System.out.println(CLASS_NAME.concat("logoutConfirm()"));
		
		String nextPage = "redirect:/admin";
		
		// 서블릿 컨테이너가 세션 전체를 무효화한다. 로그인 때 저장한 아이디도 함께 제거된다.
		session.invalidate();
		
		return nextPage;
	}
	/*
	Model 사용
	@GetMapping("listupAdmin")
	public String listupAdmin(Model model) {
		
		System.out.println(CLASS_NAME.concat("listupAdmin()"));
		
		String nextPage = "admin/member/listup_admins";
		
		List<AdminMemberDto> adminMemberDtos = adminMemberService.listupAdmin();
		
		// 첫 인수는 JSP에서 읽을 이름, 두 번째는 실제 DTO 목록이다. 이 요청의 JSP에서 c:forEach로 꺼낸다.
		model.addAttribute("adminMemberDtos", adminMemberDtos);
		
		return nextPage;
	} 
	*/
	
//	ModelAndView 사용
//	Model : 서버에서 클라이언트로 데이터만 전송할 때
//	ModelAndView : 서버에서 클라이언트로 데이터와 뷰까지 담당할 때
	@GetMapping("listupAdmin")
	public ModelAndView listupAdmin() {
		
		System.out.println(CLASS_NAME.concat("listupAdmin()"));
		
		String nextPage = "admin/member/listup_admins";
		
		List<AdminMemberDto> adminMemberDtos = adminMemberService.listupAdmin();
		
		ModelAndView modelAndView = new ModelAndView();
		modelAndView.setViewName(nextPage);
		modelAndView.addObject("adminMemberDtos", adminMemberDtos);
		
		return modelAndView;
	}
	
	/**
	 * 링크의 a_m_no 요청 값을 정수로 받아 해당 계정의 승인을 요청한다. 목록 주소로 리다이렉트해 최신 데이터를 다시 읽는다.
	 *
	 * <p>listup_admins.jsp의 승인처리 링크 → GET /admin/member/setAdminApproval?a_m_no=관리자번호 
	 * → 승인 처리 → GET /admin/member/listupAdmin.</p>
	 * @param a_m_no 승인 링크의 쿼리 매개변수에서 읽은 관리자 번호
	 * @return 승인 처리 후 목록을 다시 조회하도록 하는 리다이렉트 문자열
	 */
	@GetMapping("setAdminApproval")
	public String setAdminApproval(@RequestParam("a_m_no") int a_m_no) {
		
		System.out.println(CLASS_NAME.concat("setAdminApproval()"));
		
		// 스프링은 redirect:를 보면 브라우저에 이동 응답을 보낸다. 다음 GET에서 목록을 다시 읽으므로 방금 바뀐 승인 상태가 반영된다.
		String nextPage = "redirect:/admin/member/listupAdmin";
		
		adminMemberService.setAdminApproval(a_m_no);
		
		return nextPage;
	}
	
	@GetMapping("midifyAccountForm")
	public String midifyAccountForm(HttpSession session, Model model) {
		System.out.println(CLASS_NAME.concat("midifyAccountForm()"));
		
		String nextPage = "/admin/member/modify_account_form";
		
		Object object = session.getAttribute("signInedAdminMemberId");
		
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
