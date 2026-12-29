<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%-- 관리자 가입 정보를 입력받는다. 각 입력 요소의 name은 서버가 DTO에 값을 담을 때 사용할 이름이다. --%>
<%@ taglib prefix="library" tagdir="/WEB-INF/tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<jsp:include page="../../../include/title.jsp"></jsp:include>
<%-- 브라우저가 /resources/css/admin/create_account_form.css를 GET으로 요청한다. 스프링의 /resources/** 설정이 이 CSS 파일을 제공한다. --%>
<link rel="stylesheet" href="<c:url value="/resources/css/admin/modify_book_form.css" />" type="text/css">	
<jsp:include page="../../include/modify_book_form.jsp" />

<link rel="stylesheet" href="<c:url value="/resources/css/admin/book_cover.css" />">
</head>
<body>

	<jsp:include page="../../../include/header.jsp"></jsp:include>
	
	<jsp:include page="../../include/nav.jsp"></jsp:include>

	<section>
		<div id="section_wrap">
			<div class="word">
			 <h3>도서 수정</h3>
			</div>

			<div class="modify_book_form">
				<library:bookCover book="${bookDto}" />
				
				<form 
				action="<c:url value="/book/admin/modifyBookConfirm" />" 
				method="post" 
				name="modify_book_form"
				enctype="multipart/form-data">

				<input type="hidden" name="b_no" value="${bookDto.b_no}">
				
				<input type="text" name="b_name" value="${bookDto.b_name}" placeholder="도서의 이름을 입력하시오"> <br>
				<input type="text" name="b_author" value="${bookDto.b_author}" placeholder="저작자의 이름을 입력하시오"> <br>
				<input type="text" name="b_publisher" value="${bookDto.b_publisher}" placeholder="출판사의 이름을 입력하시오"> <br>
				<input type="text" name="b_publish_year" value="${bookDto.b_publish_year}" placeholder="출판 년도를 입력하시오"> <br>
				<input type="text" name="b_isbn" value="${bookDto.b_isbn}" placeholder="isbm을 입력하시오"> <br>
				<input type="text" name="b_call_number" value="${bookDto.b_call_number}" placeholder="b_call_number를 입력하시오"> <br>
				
				<select name="b_rental_able" required>
					<option value="">도서 대출 가능 여부</option>
					<option value="0" <c:if test="${bookDto.b_rental_able eq 0}">selected</c:if>>도서 대출 불가</option>
					<option value="1" <c:if test="${bookDto.b_rental_able eq 1}">selected</c:if>>도서 대출 가능</option>
				</select> <br>

				<input type="file" name="file"> <br>

				<input type="button" name="modify book" value="도서 수정" onclick="modifyBookForm();">
				<input type="reset" name="" value="초기화">							
			</form>
			</div>

		</div>
	</section>

	<jsp:include page="../../../include/footer.jsp"></jsp:include>

</body>	
</html>