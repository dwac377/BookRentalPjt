<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%-- 관리자 가입 정보를 입력받는다. 각 입력 요소의 name은 서버가 DTO에 값을 담을 때 사용할 이름이다. --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<jsp:include page="../../include/title.jsp"></jsp:include>
<%-- 브라우저가 /resources/css/admin/create_account_form.css를 GET으로 요청한다. 스프링의 /resources/** 설정이 이 CSS 파일을 제공한다. --%>
<link rel="stylesheet" href="<c:url value='/resources/css/admin/modify_account_form.css' />" type="text/css">	
<jsp:include page="../include/modify_account_form.jsp" />

</head>
<body>

	<jsp:include page="../../include/header.jsp"></jsp:include>
	
	<jsp:include page="../include/nav.jsp"></jsp:include>

	<section>
		<div id="section_wrap">
			<div class="word">
			 <h3>회원가입</h3>
			</div>

			<div class="modify_account_form">
				<%-- 이 폼의 action과 method를 합치면 POST /admin/member/modifyAccountConfirm이다. 
					AdminMemberController.createAccountConfirm()이 가입 결과 화면을 선택한다. --%>
				<form 
				action="<c:url value='/admin/member/modifyAccountConfirm' />" 
				method="post" 
				name="modify_account_form">

				<input type="hidden" name="a_m_no" value="${signInedAdmintMemberDto.a_m_no}">
				
				<input type="text" name="a_m_id" value="${signInedAdmintMemberDto.a_m_id}" readonly disabled placeholder="관리자 아이디 입력"> <br>
				<input type="password" name="a_m_pw" value="**********" placeholder="관리자 비밀번호 입력"> <br>
				<input type="password" name="a_m_pw_again" placeholder="관리자 비밀번호 확인"> <br>
				<input type="text" name="a_m_name" value="${signInedAdmintMemberDto.a_m_name}" placeholder="관리자 이름 입력"> <br>

				<select name="a_m_gender" id="">
					<option value="">성별을 선택하십시오</option>

					<c:set var="gender" value="${signInedAdmintMemberDto.a_m_gender}"></c:set>

					<option value="M" <c:if test="${gender eq 'M'}">selected="selected"</c:if>>남자</option>
					<option value="W" <c:if test="${gender eq 'W'}">selected="selected"</c:if>>여자</option>
				</select> <br>

				<input type="text" name="a_m_part" value="${signInedAdmintMemberDto.a_m_part}" placeholder="소속을 입력하십시오"> <br>
				<input type="text" name="a_m_position" value="${signInedAdmintMemberDto.a_m_position}" placeholder="직책을 입력하십시오"> <br>
				<input type="email" name="a_m_mail" value="${signInedAdmintMemberDto.a_m_mail}" placeholder="메일을 입력하십시오"> <br>
				<input type="text" name="a_m_phone" value="${signInedAdmintMemberDto.a_m_phone}" placeholder="전화 번호를 입력하십시오"> <br>

				<input type="button" name="" value="관리자 계정 수정" onclick="modifyAccountForm();">
				<input type="reset" name="" value="초기화">							
			</form>
			</div>

		</div>
	</section>

	<jsp:include page="../../include/footer.jsp"></jsp:include>

</body>	
</html>