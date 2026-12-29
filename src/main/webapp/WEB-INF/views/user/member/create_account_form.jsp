<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<jsp:include page="../../include/title.jsp"></jsp:include>

<link rel="stylesheet" href="<c:url value="/resources/css/user/create_account_form.css" />">

<jsp:include page="../include/create_account_form_js.jsp"></jsp:include>

</head>
<body>

	<jsp:include page="../../include/header.jsp"></jsp:include>

	<jsp:include page="../include/nav.jsp"></jsp:include>
	
	<section>
		<div id="section_wrap">
			<div class="word">
				<h3>유저 계정 생성</h3>
			</div>

			<div class="create_account_form">
				<form 
				action="<c:url value="/user/member/createAccountConfirm" />"
				name="create_account_form"
				method="post">

				<input type="text" name="u_m_id" placeholder="사용하실 아이디를 입력하세요">
				<input type="password" name="u_m_pw" placeholder="사용하실 비밀번호를 입력하세요">
				<input type="password" name="u_m_pw_again" placeholder="비밀번호를 확인하세요">
				<input type="text" name="u_m_name" placeholder="사용자의 이름을 입력하세요">

				<select name="u_m_gender">
					<option value="">성별을 선택하세요</option>
					<option value="M">남성</option>
					<option value="W">여성</option>
					<option value="BY">바이섹슈얼</option>
					<option value="HEL">헬리콥터</option>
				</select>

				<input type="text" name="u_m_mail" placeholder="사용하실 이메일을 입력하세요">
				<input type="text" name="u_m_phone" placeholder="사용하실 전화번호 입력하세요">

				<input type="button" value="계정 생성하기?" onclick="createAccountForm();">
				<input type="reset" value="다 지우기?">
				</form>
			</div>

			<div class="login">
				<a href="<c:url value="/user/member/loginForm" />">로그인</a>
			</div>
		</div>
	</section>

	<jsp:include page="../../include/footer.jsp"></jsp:include>

</body>	
</html>