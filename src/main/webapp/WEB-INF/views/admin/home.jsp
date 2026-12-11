<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%-- 관리자 홈 화면이다. 머리글과 내비게이션을 포함하고 메뉴 링크를 통해 각 기능으로 이동한다. --%>
    


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<jsp:include page="../include/title.jsp"></jsp:include>
<%-- 브라우저가 /resources/css/admin/home.css를 GET으로 요청한다. 스프링의 /resources/** 설정이 이 CSS 파일을 제공한다. --%>
<link rel="stylesheet" href="<c:url value='/resources/css/admin/home.css' />" type="text/css">	

</head>
<body>

	<jsp:include page="../include/header.jsp"></jsp:include>
	
	<jsp:include page="./include/nav.jsp"></jsp:include>

	<section>
		<div id="section_wrap">
			<div class="word">
			 <h3>관리자 화면</h3>
			</div>
		</div>
	</section>

	<jsp:include page="../include/footer.jsp"></jsp:include>

</body>	
</html>