<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%><%-- 로그인 화면에 포함되는 스크립트다. 로그인 버튼을 누르면 아이디와 비밀번호를 차례로 검사하고 폼을 제출한다. --%>

<script>

    <%-- document.login_form으로 이름이 login_form인 폼을 찾는다. alert()는 누락을 알리고 focus()는 해당 입력칸으로 커서를 옮긴다. --%>function loginForm() {
        console.log('login_form()')

        let form = document.login_form;

        if (form.a_m_id.value === '') {
            alert('관리자 아이디를 입력하세요')
            form.a_m_id.focus();
        } else if (form.a_m_pw.value === '') {
            alert('관리자 비밀번호를 입력하세요')
            form.a_m_pw.focus();

        } else {
            <%-- 입력 검사를 통과했다. 브라우저가 폼의 action 주소로 method에 지정된 방식의 요청을 보낸다. --%>
            form.requestSubmit();
        }
    }

</script>
  