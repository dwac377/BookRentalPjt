<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%-- 상위 JSP의 head 안에서 공통 스타일시트와 브라우저 탭 제목을 설정한다. --%>
	
	<%-- 브라우저가 /resources/css/common/common.css를 GET으로 요청한다. 스프링의 /resources/** 설정이 이 CSS 파일을 제공한다. --%>
	<link href="<c:url value='/resources/css/common/common.css' />" rel="stylesheet" type="text/css">
	
	<title>Book Rental</title>