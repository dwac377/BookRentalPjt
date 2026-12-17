<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

    <script>

        function deleteBook(b_no) {
            console.log("deleteBook() called");
            console.log("b_no: " + b_no);

            let result = confirm("정말로 삭제하시겠습니까?");

            if (result) {
                location.href = "<c:url value='/book/admin/deleteBookConfirm?b_no=' />" + b_no;
            }   

        }

    </script>