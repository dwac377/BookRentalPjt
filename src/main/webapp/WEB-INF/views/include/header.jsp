<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%-- 여러 화면에서 함께 사용하는 머리글이다. 상단 메뉴와 도서관 서비스 제목을 표시한다. --%>

<%-- 브라우저가 /resources/css/include/header.css를 GET으로 요청한다. 스프링의 /resources/** 설정이 이 CSS 파일을 제공한다. --%>
<link rel="stylesheet" href="<c:url value='/resources/css/include/header.css' />" type="text/css">

	<header>
	
	<div id="header_wrap">
	
		<div class="menu">
			<ul>			
				<%-- 아래 두 링크는 href가 비어 있어 현재 주소로 이동한다. 프로젝트의 홈 매핑은 사용자 홈 /와 관리자 홈 /admin이다. --%>
				<li><a href="" class="user">유저 화면</a></li>
				<li><a href="" class="admin">관리자 화면</a></li>
			</ul>
		</div>
		
		<div class="title">
			<h3>대전 도서관 - 도서 대여 서비스</h3>
		</div>
	
	</div>
	
	</header>