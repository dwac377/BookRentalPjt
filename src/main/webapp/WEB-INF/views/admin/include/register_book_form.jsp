<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

    <script>

        function registerBookForm() {
            console.log("registerBookForm")

            let form = document.register_book_form

            if (form.b_name.value === '') {
                alert('도서의 이름을 작성하시오')
            } else if (form.b_author.value === '') {
                alert('저작자의 이름을 작성하시오')
            } else if (form.b_publisher.value === '') {
                alert('출판사의 이름을 작성하시오')
            } else if (form.b_publish_year.value === '') {
                alert('출판 년도를 작성하시오')
            } else if (form.b_isbn.value === '') {
                alert('isbm을 작성하시오')
            } else if (form.b_call_number.value === '') {
                alert('b_call_number를 작성하시오')
            } else if (form.b_rental_able.value === '') {
                alert('대출 여부를 작성하시오')
            } else {
                form.requestSubmit();
            }
        }

    </script>