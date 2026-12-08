<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
	<nav>
		<div id="nav_wrap">		
			<div class="menu">			
				<ul>
					<li><a href="">로그인</a></li>
					<li><a href="">회원가입</a></li>
					<li><a href="">로그아웃</a></li>
					<li><a href="">계정수정</a></li>
					<li><a href="">관리자목록</a></li>
					<li><a href="">대출도서</a></li>
					<li><a href="">전체도서</a></li>
					<li><a href="">희망도서(입고처리)</a></li>
					<li><a href="">도서등록</a></li>
				</ul>			
			</div>
			
			<div class="search">
				<form action="" method="get" name="search_book_form">
				
					<input type="text" name="b_name" placeholder="찾으시려는 책 이름을 입력하세요">
					<input type="button" name="search" onclick="searchBookForm();">
				
				</form>
			</div>					
		</div>	
	</nav>