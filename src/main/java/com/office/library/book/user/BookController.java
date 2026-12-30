package com.office.library.book.user;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.office.library.book.BookDto;
import com.office.library.user.member.UserMemberService;

import lombok.RequiredArgsConstructor;

//@Controller("user.BookController")
@Controller
@RequestMapping("/book/user")
@RequiredArgsConstructor
public class BookController {

	
	final private BookService bookService;
	final private String CLASS_NAME = "[BookController]";
	final private UserMemberService userMemberService;
	
	@GetMapping("/searchBookConfirm")
	public String searchBookConfirm(BookDto dto, Model model) {
		System.out.println(CLASS_NAME.concat("searchBookConfirm()"));
		
		String nextPage = "user/book/search_book";
		
		List<BookDto> bookDtos = 
				bookService.searchBookConfirm(dto);
		
		model.addAttribute("bookDtos", bookDtos);
		
		return nextPage;
	}
	
	@GetMapping("/bookDetail")
	public String bookDetail(@RequestParam int b_no, Model model) {
		System.out.println(CLASS_NAME.concat("searchBookConfirm()"));
		
		String nextPage = "user/book/book_detail";
		
		BookDto dto = bookService.bookDetail(b_no);
		
		model.addAttribute("dto", dto);
		
		return nextPage;
	}
	
	@GetMapping("/rentalBookConfirm")
	public String rentalBookConfirm(@RequestParam int b_no,
											HttpSession session) {	
		
		System.out.println(CLASS_NAME.concat("rentalBookConfirm()"));
		String nextPage = "user/book/rental_book_ok";
		Object object = session.getAttribute("signInedUserMemberId");
		
		if (object == null) {
			return "redirect:/user/member/loginForm";
		}
		
		int u_m_no = userMemberService.getUserMemberNo(String.valueOf(object));	
		int result = bookService.rentalBookConfirm(b_no, u_m_no);
		
		if (result <= 0) 
			nextPage = "user/book/rental_book_ng";
		
		
		return nextPage;	
	}
	
}
