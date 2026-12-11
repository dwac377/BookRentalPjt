<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%-- 가입 결과가 성공 코드가 아닐 때 컨트롤러가 선택하는 화면이다. 아래 링크로 가입이나 로그인을 다시 시도할 수 있다. --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<jsp:include page="../../include/title.jsp"></jsp:include>
<%-- 브라우저가 /resources/css/admin/create_account_result.css를 GET으로 요청한다. 스프링의 /resources/** 설정이 이 CSS 파일을 제공한다. --%>
<link rel="stylesheet" href="<c:url value='/resources/css/admin/create_account_result.css' />" type="text/css">	

</head>
<body>

	<jsp:include page="../../include/header.jsp"></jsp:include>
	
	<jsp:include page="../include/nav.jsp"></jsp:include>

	<section>
		<div id="section_wrap">
			<div class="word">
			 <h3>회원가입 성공</h3>
			</div>

			<div class="others">
				<%-- 회원가입 링크 → GET /admin/member/createAccountForm → AdminMemberController.createAccountForm() → 가입 양식(create_account_form.jsp). --%>
				<a href="<c:url value='/admin/member/createAccountForm' />">회원가입</a>
				<%-- 로그인 링크 → GET /admin/member/loginForm → AdminMemberController.loginForm() → 로그인 양식(login_form.jsp). --%>
				<a href="<c:url value='/admin/member/loginForm' />">로그인</a>
			</div>

		</div>
	</section>

	<jsp:include page="../../include/footer.jsp"></jsp:include>

</body>	
</html>