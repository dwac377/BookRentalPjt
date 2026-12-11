<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%-- 여러 화면의 맨 아래에 공통으로 들어가는 저작권 문구를 표시한다. --%>
    

<%-- 브라우저가 /resources/css/include/footer.css를 GET으로 요청한다. 스프링의 /resources/** 설정이 이 CSS 파일을 제공한다. --%>
<link rel="stylesheet" href="<c:url value='/resources/css/include/footer.css' />" type="text/css">

<footer>
		<div id="footer_wrap">		
			<div class="office_info">
				Copyright OFFICE Corp.ALL rights Reserved.
			</div>
		</div>
	</footer>