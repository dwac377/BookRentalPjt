<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

    <script>

        const loginFrom = () => {
            console.log('loginFrom')
            
            let form = document.login_form

            if (form.u_m_id.value === '') {
                alert('아이디를 입력하세요')
                form.u_m_id.focus();

            } else if (form.u_m_pw.value === '') {
                alert('비밀번호를 입력하세요')
                form.u_m_pw.focus();
            } else {
                form.submit();
            }
        }

    </script>



