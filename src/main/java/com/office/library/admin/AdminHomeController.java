package com.office.library.admin;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * 관리자 홈 주소를 관리자용 JSP에 연결한다.
 * <p>클래스의 /admin을 아래 메서드 경로 앞에 붙인다.</p>
 */
@Controller
@RequestMapping("/admin")
public class AdminHomeController {
	
	/**
	 * 관리자 홈 요청을 받아 admin/home.jsp에 대응하는 뷰 이름을 반환한다.
	 *
	 * <p>/admin과 /admin/ 두 주소에서 이 메서드를 호출한다. 로그아웃 처리 후 브라우저가 /admin으로 다시 오면 admin/home.jsp를 렌더링한다.</p>
	 * @return 뷰 리졸버가 /WEB-INF/views/admin/home.jsp로 연결하는 뷰 이름
	 */
	@RequestMapping({"", "/"})
	public String home() {
		
		System.out.println("[AdminHomeController] home()");
		String nextPage = "admin/home";
		
		return nextPage;
		
	
		
	}
	
	

}
