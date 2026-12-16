<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%-- 관리자 가입 정보를 입력받는다. 각 입력 요소의 name은 서버가 DTO에 값을 담을 때 사용할 이름이다. --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<jsp:include page="../../../include/title.jsp"></jsp:include>
<%-- 브라우저가 /resources/css/admin/create_account_form.css를 GET으로 요청한다. 스프링의 /resources/** 설정이 이 CSS 파일을 제공한다. --%>
<link rel="stylesheet" href="<c:url value='/resources/css/admin/search_book.css' />" type="text/css">	

</head>
<body>

	<jsp:include page="../../../include/header.jsp"></jsp:include>
	
	<jsp:include page="../../include/nav.jsp"></jsp:include>

	<section>
		<div id="section_wrap">
			<div class="word">
			 <h3>검색 결과</h3>
			</div>

			<div class="book_list">
				<table>
					<thead>
						<tr>
							<th>도서명</th>
							<th>저자</th>
							<th>발행처</th>
							<th>발행연도</th>
							<th>ISBN</th>
							<th>청구기호</th>
							<th>대출가능</th>
						</tr>
					</thead>

					<tbody>
						<c:forEach var="item" items="${bookDtos}">
							<tr>
								<td>
									<c:url value="/book/admin/bookDetail" var="detail_url">
										<c:param name="b_no" value="${item.b_no}" />
									</c:url>

									<a href="${detail_url}">
										<c:out value="${item.b_name}" />
									</a>
								</td>

								<td>${item.b_author}</td>
								<td>${item.b_publisher}</td>
								<td>${item.b_publish_year}</td>
								<td>${item.b_isbn}</td>
								<td>${item.b_call_number}</td>
								<td>									
									<c:choose>
										<c:when test="${item.b_rental_able eq '0'}">
											대출 중											
										</c:when>
										<c:when test="${item.b_rental_able eq '1'}">
											대출 가능
										</c:when>
										<c:otherwise>
											대출 불가
										</c:otherwise>
									</c:choose>
								</td>
							</tr>
						</c:forEach>
					</tbody>
				</table>

			</div>

		</div>
	</section>

	<jsp:include page="../../../include/footer.jsp"></jsp:include>

</body>	
</html>