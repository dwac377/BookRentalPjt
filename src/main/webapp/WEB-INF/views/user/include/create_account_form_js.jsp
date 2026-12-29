<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

    <script>

        const createAccountForm = () => {
            console.log('createAccountForm')
            
            let form = document.create_account_form

            if (form.u_m_id.value === '') {
                alert('사용하실 아이디를 입력하세요')
                form.u_m_id.focus();

            } else if (form.u_m_pw.value === '') {
                alert('사용하실 비밀번호를 입력하세요')
                form.u_m_pw.focus();

            } else if (form.u_m_pw_again.value === ''
                        || 
                       form.u_m_pw.value !== form.u_m_pw_again.value) {
                alert('비밀번호 확인이 틀렸습니다')
                form.u_m_pw_again.focus();

            } else if (form.u_m_gender.value === '') {
                alert('성별을 선택하세요')
                form.u_m_gender.focus();

            } else if (form.u_m_mail.value === '') {
                alert('사용하실 메일를 입력하세요')
                form.u_m_mail.focus.focus();

            } else if (form.u_m_phone.value === '') {
                alert('사용하실 전화번호를 입력하세요')
                form.u_m_phone.focus();
            } else {
                form.submit();
            }
        }

    </script>



