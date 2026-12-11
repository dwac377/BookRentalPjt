<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%-- 컨트롤러가 로그인에 성공했을 때 선택하는 화면이다. 로그인 아이디는 이미 세션에 저장돼 있다. --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<jsp:include page="../../include/title.jsp"></jsp:include>
<%-- 브라우저가 /resources/css/admin/login_result.css를 GET으로 요청한다. 스프링의 /resources/** 설정이 이 CSS 파일을 제공한다. --%>
<link rel="stylesheet" href="<c:url value='/resources/css/admin/login_result.css' />" type="text/css">	

</head>
<body>

	<jsp:include page="../../include/header.jsp"></jsp:include>
	
	<jsp:include page="../include/nav.jsp"></jsp:include>

	<section>
		<div id="section_wrap">
			<div class="word">
			 <h3>로그인 성공</h3>
			</div>

			<div class="others">
				<%-- 로그아웃 링크 → GET /admin/member/logoutConfirm → logoutConfirm()이 세션을 종료 → /admin으로 리다이렉트. --%>
				<a href="<c:url value='/admin/member/logoutConfirm' />">로그아웃</a>
				<%-- 정보수정 링크는 GET /admin/member/modifyAccountForm을 요청한다. 현재 프로젝트에는 이 주소를 받는 컨트롤러 매핑이 없다. --%>
				<a href="<c:url value='/admin/member/modifyAccountForm' />">정보수정</a>
			</div>
		</div>
	</section>

	<jsp:include page="../../include/footer.jsp"></jsp:include>

</body>	
</html>