<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%-- 관리자 가입 정보를 입력받는다. 각 입력 요소의 name은 서버가 DTO에 값을 담을 때 사용할 이름이다. --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<jsp:include page="../../../include/title.jsp"></jsp:include>

<link rel="stylesheet" href="<c:url value='/resources/css/admin/book_detail.css' />" type="text/css">	

</head>
<body>

	<jsp:include page="../../../include/header.jsp"></jsp:include>
	
	<jsp:include page="../../include/nav.jsp"></jsp:include>

	<section>
		<div id="section_wrap">

			<div class="word">
			 <h3>도서 정보</h3>
			</div>

			<div class="book_detail">
				<ul>
					<li>
						<img src="<c:url value="/libraryUploadImg/${bookDto.b_thumbnail}" />" alt="">
					</li>
					<li>
						<table>
							<tr>
								<td>도서명</td>
								<td>${bookDto.b_name}</td>
							</tr>
							<tr>
								<td>저자</td>
								<td>${bookDto.b_author}</td>
							</tr>
							<tr>
								<td>발행처</td>
								<td>${bookDto.b_publisher}</td>
							</tr>
							<tr>
								<td>발행년월</td>
								<td>${bookDto.b_publish_year}</td>
							</tr>
							<tr>
								<td>ISBN</td>
								<td>${bookDto.b_isbn}</td>
							</tr>
							<tr>
								<td>청구기호</td>
								<td>${bookDto.b_call_number}</td>
							</tr>
							<tr>
								<td>대출여부</td>
								<td>${bookDto.b_rental_able}</td>
							</tr>
							<tr>
								<td>등록일</td>
								<td>${bookDto.b_lag_date}</td>
							</tr>
							<tr>
								<td>수정일</td>
								<td>${bookDtob.b_mod_date}</td>
							</tr>
						</table>
					</li>
				</ul>
			</div>

		</div>
	</section>

	<jsp:include page="../../../include/footer.jsp"></jsp:include>

</body>	
</html>