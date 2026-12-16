<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%><%-- 로그인 화면에 포함되는 스크립트다. 로그인 버튼을 누르면 아이디와 비밀번호를 차례로 검사하고 폼을 제출한다. --%>

<script>

    function findPasswordForm() {
        console.log('findPasswordForm()')

        let form = document.find_password_form;

        if (form.a_m_id.value === '') {
            alert('관리자 아이디를 입력하세요')
            form.a_m_id.focus();
        } else if (form.a_m_name.value === '') {
            alert('관리자 이름를 입력하세요')
            form.a_m_name.focus();

        } else if (form.a_m_mail.value === '') {
            alert('관리자 메일을 입력하세요')
            form.a_m_mail.focus();

        } else {
            form.requestSubmit();
        }
    }

</script>
  