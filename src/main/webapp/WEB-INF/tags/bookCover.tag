<%@ tag pageEncoding="UTF-8" trimDirectiveWhitespaces="true" %>
<%@ attribute name="book" required="true" type="com.office.library.book.BookDto" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="file" value="${book.b_thumbnail}" />
<c:choose>
    <c:when test="${not empty file and file.matches('[A-Za-z0-9_-]+[.][A-Za-z0-9]+')}">
        <%-- 프로젝트에 포함한 표지와 새 업로드는 각각 같은 파일명으로 찾는다. --%>
        <c:set var="packaged" value="/resources/img/books/${file}" />
        <c:set var="uploaded" value="/libraryUploadImg/${file}" />
        <c:url var="coverUrl" value="${not empty pageContext.servletContext.getResource(packaged) ? packaged : uploaded}" />
        <img class="book-cover" src="${coverUrl}" alt="<c:out value='${book.b_name}' /> 표지"
             onerror="this.replaceWith('표지 없음')">
    </c:when>
    <c:otherwise><span class="book-cover-empty">표지 없음</span></c:otherwise>
</c:choose>
