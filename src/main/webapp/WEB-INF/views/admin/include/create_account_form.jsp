<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%><%-- 가입 화면의 버튼이 호출하는 입력 검사 함수다. 필요한 값을 확인한 뒤 폼을 서버로 제출한다. --%>

<script>

    <%-- value로 입력한 문자열을 읽어 비밀번호 확인값까지 비교한다. 잘못된 항목은 alert()로 알리고 focus()로 다시 입력할 위치를 지정한다. --%>function createAccountForm() {
        console.log('createAccountForm')

        let form = document.create_account_form;

        if (form.a_m_id.value === '') {
            alert('관리자 아이디를 입력하세요')
            form.a_m_id.focus();
        } else if (form.a_m_pw.value === '') {
            alert('관리자 비밀번호를 입력하세요')
            form.a_m_pw.focus();

        } else if (form.a_m_pw_again.value === '') {
            alert('관리자 비밀번호 확인을 입력하세요')
            form.a_m_pw_again.focus();

        } else if (form.a_m_pw.value !== form.a_m_pw_again.value) {
            alert('비밀번호 확인이 일치하지 않습니다')
            form.a_m_pw.value = '';
            form.a_m_pw_again.value = '';
            form.a_m_pw.focus();

        } else if (form.a_m_name.value === '') {
            alert('관리자 이름을 입력하세요')
            form.a_m_name.focus();

        } else if (form.a_m_gender.value === '') {
            alert('관리자 성별을 입력하세요')
            form.a_m_gender.focus();
        } else if (form.a_m_part.value === '') {
            alert('관리자 소속을 입력하세요')
            form.a_m_part.focus();

        } else if (form.a_m_position.value === '') {
            alert('관리자 직책을 입력하세요')
            form.a_m_position.focus();

        } else if (form.a_m_mail.value === '') {
            alert('관리자 메일을 입력하세요')
            form.a_m_mail.focus();

        } else if (form.a_m_phone.value === '') {
            alert('관리자 전화번호를 입력하세요')
            form.a_m_phone.focus();
        } else {
            <%-- 입력 검사를 통과했다. 브라우저가 폼의 action 주소로 method에 지정된 방식의 요청을 보낸다. --%>
            form.requestSubmit();
        }
    }

</script>
  