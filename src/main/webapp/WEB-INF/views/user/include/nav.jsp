<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<link rel="stylesheet" href="<c:url value="/resources/css/user/include/nav.css" />" type="text/css">

<jsp:include page="./nav_js.jsp" />

<nav>
		<div id="nav_wrap">
		
			<%
				Object object = session.getAttribute("signInedUserMemberId");
				if (object != null) {
			%>		
					<div class="menu">			
					<ul>
						
						<li><a href="<c:url value="/user/member/logoutConfirm" />">로그아웃</a></li>						
						<li><a href="<c:url value="/user/member/midifyAccountForm" />">계정수정</a></li>
						<li><a href="<c:url value="/book/user/enterBookshelf" />">나의책장</a></li>
					</ul>			
				</div>
			<%						
				} else {
			%>		
				<div class="menu">			
					<ul>
						<li><a href="<c:url value="/user/member/loginForm" />">로그인</a></li>
						<li><a href="<c:url value="/user/member/createAccountForm" />">회원가입</a></li>
					</ul>			
				</div>
			<%		
				}
			%>
							
			<div class="search">
				<form action="<c:url value="/book/user/searchBookConfirm" />" method="get" name="search_book_form">
				
					<input type="text" name="b_name" placeholder="찾으시려는 책 이름을 입력하세요">
					<input type="button" name="search" value="검색하기" onclick="searchBookForm();">
				
				</form>
			</div>					
		</div>	
	</nav>