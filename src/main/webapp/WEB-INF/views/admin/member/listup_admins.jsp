<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%-- 컨트롤러가 모델에 담은 관리자 목록을 표로 표시한다. 각 행의 승인 값에 따라 승인 링크 또는 완료 문구를 보여 준다. --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<jsp:include page="../../include/title.jsp"></jsp:include>
<%-- 브라우저가 /resources/css/admin/listup_admins.css를 GET으로 요청한다. 스프링의 /resources/** 설정이 이 CSS 파일을 제공한다. --%>
<link rel="stylesheet" href="<c:url value='/resources/css/admin/listup_admins.css' />" type="text/css">	
<jsp:include page="../include/login_form.jsp" />

</head>
<body>

	<jsp:include page="../../include/header.jsp"></jsp:include>
	
	<jsp:include page="../include/nav.jsp"></jsp:include>

	<section>
		<div id="section_wrap">
			<div class="word">
			 <h3>관리자 목록</h3>
			</div>

			<div class="admin_list">
                <table>
                    <thead>
                        <tr>
                            <th>계정</th>
                            <th>이름</th>
                            <th>성별</th>
                            <th>부서</th>
                            <th>직책</th>
                            <th>메일</th>
                            <th>연락처</th>
                            <th>승인</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%-- 모델의 adminMemberDtos를 순회한다. 반복할 때마다 item은 현재 행에 표시할 관리자 DTO 한 개를 가리킨다. --%>
                        <c:forEach var="item" items="${adminMemberDtos}">
                        <tr>
                            <td>${item.a_m_id}</td>
                            <td>${item.a_m_name}</td>
                            <td>${item.a_m_gender}</td>
                            <td>${item.a_m_part}</td>
                            <td>${item.a_m_position}</td>
                            <td>${item.a_m_mail}</td>
                            <td>${item.a_m_phone}</td>
                            <td>
                                <%-- 같은 행에서 여러 조건을 위에서부터 검사하고 처음 일치한 분기만 표시한다. --%>
                                <c:choose>
                                    <c:when test="${item.a_m_approval eq 0}">
                                        <%-- 현재 행의 관리자 번호를 쿼리 매개변수로 붙여 링크 주소를 approval_url에 저장한다. --%>
                                        <c:url value="/admin/member/setAdminApproval" var="approval_url">
                                            <%-- c:param이 현재 DTO의 관리자 번호를 URL 매개변수에 넣는다. 클릭하면 컨트롤러의 @RequestParam("a_m_no")이 이 값을 받는다. --%><c:param name="a_m_no" value="${item.a_m_no}"></c:param>
                                        </c:url>
                                        <%-- 승인처리 클릭 → 위에서 만든 주소로 GET → setAdminApproval() → 처리 후 목록 주소로 다시 이동한다. --%>
                                        <a href="${approval_url}">승인처리</a>                                            
                                    </c:when>                                   

                                    <c:when test="${item.a_m_approval eq 1}">
                                        <p>승인완료</p>
                                    </c:when>
                                </c:choose>
                            </td>                           
                        </tr>
                        </c:forEach>
                    </tbody>
                </table>

                

                

            </div>

		</div>
	</section>

	<jsp:include page="../../include/footer.jsp"></jsp:include>

</body>	
</html>