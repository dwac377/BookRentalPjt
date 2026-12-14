<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%><%-- 로그인 화면에 포함되는 스크립트다. 로그인 버튼을 누르면 아이디와 비밀번호를 차례로 검사하고 폼을 제출한다. --%>

<script>

    function loginForm() {
        console.log('login_form()')

        let form = document.login_form;

        if (form.a_m_id.value === '') {
            alert('관리자 아이디를 입력하세요')
            form.a_m_id.focus();
        } else if (form.a_m_pw.value === '') {
            alert('관리자 비밀번호를 입력하세요')
            form.a_m_pw.focus();

        } else {

            form.requestSubmit();
        }
    }

</script>
  