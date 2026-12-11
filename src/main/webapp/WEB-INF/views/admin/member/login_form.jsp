<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%-- 로그인 양식을 표시한다. 제출 버튼은 포함된 스크립트의 loginForm()을 호출한다. --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<jsp:include page="../../include/title.jsp"></jsp:include>
<%-- 브라우저가 /resources/css/admin/create_account_form.css를 GET으로 요청한다. 스프링의 /resources/** 설정이 이 CSS 파일을 제공한다. --%>
<link rel="stylesheet" href="<c:url value='/resources/css/admin/create_account_form.css' />" type="text/css">	
<%-- jsp:include가 입력 검사용 스크립트를 이 페이지에 포함한다. 버튼을 클릭하면 브라우저가 그 안의 loginForm()을 실행한다. --%><jsp:include page="../include/login_form.jsp" />

</head>
<body>

	<jsp:include page="../../include/header.jsp"></jsp:include>
	
	<jsp:include page="../include/nav.jsp"></jsp:include>

	<section>
		<div id="section_wrap">
			<div class="word">
			 <h3>로그인</h3>
			</div>

			<div class="login_form create_account_form">
				<%-- 이 폼의 action과 method를 합치면 POST /admin/member/loginConfirm이다. AdminMemberController.loginConfirm()이 확인하고 성공·실패 화면을 선택한다. --%>
				<form 
				action="<c:url value='/admin/member/loginConfirm' />" 
				method="post" 
				name="login_form">
				
				<input type="text" name="a_m_id" placeholder="관리자 아이디 입력"> <br>
				<input type="password" name="a_m_pw" placeholder="관리자 비밀번호 입력"> <br>

				<input type="button" name="" value="로그인" onclick="loginForm();">
				<input type="reset" name="" value="초기화">							
			</form>
			</div>

			<div class="others login">
				<%-- 비밀번호 찾기 링크는 GET /admin/member/findPasswordForm을 요청한다. 현재 프로젝트에는 이 주소를 받는 컨트롤러 매핑이 없다. --%>
				<a href="<c:url value='/admin/member/findPasswordForm' />">비밀번호 찾기</a>
				<%-- 회원가입 링크 → GET /admin/member/createAccountForm → AdminMemberController.createAccountForm() → 가입 양식(create_account_form.jsp). --%>
				<a href="<c:url value='/admin/member/createAccountForm' />">회원가입</a>
			</div>
		</div>
	</section>

	<jsp:include page="../../include/footer.jsp"></jsp:include>

</body>	
</html>