<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<jsp:include page="../../include/title.jsp"></jsp:include>

<link rel="stylesheet" href="<c:url value="/resources/css/user/login_form.css" />">

<jsp:include page="../include/login_form_js.jsp"></jsp:include>

</head>
<body>

	<jsp:include page="../../include/header.jsp"></jsp:include>

	<jsp:include page="../include/nav.jsp"></jsp:include>
	
	<section>
		<div id="section_wrap">
			<div class="word">
				<h3>로그인!</h3>
			</div>

			<div class="login_form">
				<form 
				action="<c:url value="/user/member/loginConfirm" />"
				name="login_form"
				method="post">

				<input type="text" name="u_m_id" placeholder="아이디를 입력하세요">
				<input type="password" name="u_m_pw" placeholder="비밀번호를 입력하세요">

				<input type="button" value="로그인 하기?" onclick="loginFrom();">
				<input type="reset" value="다 지우기?">
				</form>
			</div>

			<div class="others">
				<a href="<c:url value="/user/member/createAccountForm" />">회원가입?</a>
				<a href="<c:url value="/user/member/findPasswordForm" />">비밀번호 찾기?</a>
			</div>
		</div>
	</section>

	<jsp:include page="../../include/footer.jsp"></jsp:include>

</body>	
</html>