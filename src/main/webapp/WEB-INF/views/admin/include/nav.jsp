<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%-- 브라우저가 /resources/css/admin/include/nav.css를 GET으로 요청한다. 스프링의 /resources/** 설정이 이 CSS 파일을 제공한다. --%>
<link rel="stylesheet" href="<c:url value="/resources/css/admin/include/nav.css" />" type="text/css">

<jsp:include page="./nav_sj.jsp" />


	<nav>
		<div id="nav_wrap">
		
			<%-- getAttribute()가 현재 세션에서 로그인 컨트롤러가 저장한 키의 값을 읽는다. 값이 없으면 null이어서 아래쪽 비로그인 메뉴로 분기한다. --%><%
				Object object = session.getAttribute("signInedAdminMemberId");
				if (object != null) {
			%>		
					<div class="menu">			
					<ul>
						<%-- 로그아웃 링크 → GET /admin/member/logoutConfirm → logoutConfirm()이 세션을 종료 → /admin으로 리다이렉트. --%>
						<li><a href="<c:url value="/admin/member/logoutConfirm" />">로그아웃</a></li>
						
						<li><a href="<c:url value="/admin/member/midifyAccountForm" />">계정수정</a></li>
						
						<%-- 세션에 저장된 아이디가 조건에 맞을 때만 관리자 목록 링크를 화면에 포함한다. --%>
						<c:if test="${signInedAdminMemberId eq 'super admin' }">
							<%-- 관리자목록 링크 → GET /admin/member/listupAdmin → listupAdmin()이 관리자 목록을 조회 → listup_admins.jsp. --%>
							<li><a href="<c:url value="/admin/member/listupAdmin" />">관리자목록</a></li>
						</c:if>
						
						<%-- 아래 네 도서 메뉴는 모두 href가 비어 있어 현재 주소로 이동한다. 각각의 도서 기능에 연결하려면 해당 GET 주소가 필요하다. --%>
						<li><a href="">대출도서</a></li>
						<li><a href="<c:url value="/book/admin/getAllBooks" />">전체도서</a></li>
						<li><a href="">희망도서(입고처리)</a></li>
						<li><a href="<c:url value="/book/admin/registerBookForm" />">도서등록</a></li>
					</ul>			
				</div>
			<%						
				} else {
			%>		
				<div class="menu">			
					<ul>
						<%-- 로그인 링크 → GET /admin/member/loginForm → AdminMemberController.loginForm() → 로그인 양식(login_form.jsp). --%>
						<li><a href="<c:url value="/admin/member/loginForm" />">로그인</a></li>
						<%-- 회원가입 링크 → GET /admin/member/createAccountForm → AdminMemberController.createAccountForm() → 가입 양식(create_account_form.jsp). --%>
						<li><a href="<c:url value="/admin/member/createAccountForm" />">회원가입</a></li>
					</ul>			
				</div>
			<%		
				}
			%>
				

			
			<div class="search">
				<form action="<c:url value="/book/admin/searchBookConfirm" />" method="get" name="search_book_form">
				
					<input type="text" name="b_name" placeholder="찾으시려는 책 이름을 입력하세요">
					<input type="button" name="search" value="검색하기" onclick="searchBookForm();">
				
				</form>
			</div>					
		</div>	
	</nav>