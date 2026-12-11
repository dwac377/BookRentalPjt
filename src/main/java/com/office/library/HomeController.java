package com.office.library;

import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

/**
 * Handles requests for the application home page.
 * 사이트 첫 화면을 담당한다. 현재 시각을 요청 언어에 맞게 표시할 문자열로 만들어 JSP에 전달한다.
 */
@Controller
public class HomeController {
	
	// SLF4J의 getLogger()로 이 컨트롤러 이름에 연결된 로거를 한 번 얻어 둔다.
	private static final Logger logger = LoggerFactory.getLogger(HomeController.class);
	
	/**
	 * Simply selects the home view to render by returning its name.
	 * 요청의 언어·지역 정보로 현재 시각을 포맷한다. 모델의 serverTime에 담고 home.jsp를 선택한다.
	 * <p>앱 루트로 보낸 GET 요청을 받는다. 예를 들어 컨텍스트 경로가 /library이면 브라우저 주소는 /library/이고, 응답에 사용할 파일은 /WEB-INF/views/home.jsp이다.</p>
	 * @param locale 요청의 언어·지역 정보
	 * @param model JSP로 값을 전달하는 스프링 모델
	 * @return 기본 홈 JSP에 대응하는 뷰 이름
	 */
	@RequestMapping(value = "/", method = RequestMethod.GET)
	public String home(Locale locale, Model model) {
		// info()는 정보 수준의 로그를 남긴다. 중괄호 자리에는 요청에서 받은 locale이 표시된다.
		logger.info("Welcome home! The client locale is {}.", locale);
		
		Date date = new Date();
		// 앞의 LONG은 날짜, 뒤의 LONG은 시간 표시 형식이다. locale에 맞는 포매터를 만든다.
		DateFormat dateFormat = DateFormat.getDateTimeInstance(DateFormat.LONG, DateFormat.LONG, locale);
		
		// format()이 Date의 시각을 그 형식대로 표시할 문자열로 변환한다.
		String formattedDate = dateFormat.format(date);
		
		// home.jsp가 모델의 serverTime을 읽어 화면에 출력한다.
		model.addAttribute("serverTime", formattedDate );
		
		return "home";
	}
	
}
