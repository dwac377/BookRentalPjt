<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%-- 로그인 서비스가 아이디를 반환하지 못하면 이 화면을 표시한다. 로그인 링크를 누르면 양식을 다시 연다. --%>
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
			 <h3>로그인 실패</h3>
			 <span>(만약 관리자 회원가입을 했다면, 최고 관리자의 승인을 받아야합니다.)</span>
			</div>

			<div class="others">
				<%-- 로그인 링크 → GET /admin/member/loginForm → AdminMemberController.loginForm() → 로그인 양식(login_form.jsp). --%>
				<a href="<c:url value='/admin/member/loginForm' />">로그인</a>
				<%-- 회원가입 링크 → GET /admin/member/createAccountForm → AdminMemberController.createAccountForm() → 가입 양식(create_account_form.jsp). --%>
				<a href="<c:url value='/admin/member/createAccountForm' />">회원가입</a>
			</div>
		</div>
	</section>

	<jsp:include page="../../include/footer.jsp"></jsp:include>

</body>	
</html>