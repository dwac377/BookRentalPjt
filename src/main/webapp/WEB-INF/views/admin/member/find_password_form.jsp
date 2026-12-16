<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<jsp:include page="../../include/title.jsp"></jsp:include>

<link rel="stylesheet" href="<c:url value='/resources/css/admin/find_password_form.css' />" type="text/css">

<jsp:include page="../include/find_password_form.jsp"></jsp:include>

</head>
<body>

	<jsp:include page="../../include/header.jsp"></jsp:include>
	
	<jsp:include page="../include/nav.jsp"></jsp:include>

	<section>
		<div id="section_wrap">
			<div class="word">
			 <h3>비밀번호 찾기</h3>
			 <p>임시 비밀번호를 보내드립니다</p>
			</div>

			<div class="find_password_form">
				<form 
				action="<c:url value='/admin/member/findPasswordConfirm' />" 
				method="post" 
				name="find_password_form">				
					<input type="text" name="a_m_id" placeholder="관리자 아이디 입력"> <br>
					<input type="text" name="a_m_name" placeholder="관리자 이름 입력"> <br>
					<input type="text" name="a_m_mail" placeholder="관리자 메일 입력"> <br>

					<input type="button" name="" value="비밀번호 찾기" onclick="findPasswordForm();">
					<input type="reset" name="" value="초기화">							
				</form>
			</div>

			<div class="others">				
				<a href="<c:url value='/admin/member/createAccountForm' />">회원가입</a>				
				<a href="<c:url value='/admin/member/loginForm' />">로그인></a>
			</div>
		</div>
	</section>

	<jsp:include page="../../include/footer.jsp"></jsp:include>

</body>	
</html>