package com.office.library.book.user;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.office.library.book.BookDto;
import com.office.library.book.admin.util.UploadFileService;

import lombok.RequiredArgsConstructor;

//@Controller("user.BookController")
@Controller
@RequestMapping("/book/user")
@RequiredArgsConstructor
public class BookController {

	
	final private BookService bookService;
	final private String CLASS_NAME = "[BookController]";
	final private UploadFileService fileService;
	
	@GetMapping("/searchBookConfirm")
	public String searchBookConfirm(BookDto dto) {
		System.out.println(CLASS_NAME.concat("searchBookConfirm()"));
		
		String nextPage = "";
		
		return nextPage;
	}
	
}
