package com.office.library.book.admin;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.office.library.book.BookDto;
import com.office.library.book.admin.util.UploadFileService;

@Controller
@RequestMapping("/book/admin")
public class BookController {

	
	final private BookService bookService;
	final private String CLASS_NAME = "[BookController]";
	final private UploadFileService fileService;
	
	@Autowired
	public BookController(BookService bookService, UploadFileService fileService) {
		this.bookService = bookService;
		this.fileService = fileService;
	}
	
//	도서 등록 양식
	@GetMapping("/registerBookForm")
	public String registerBookForm() {
		
		System.out.println(CLASS_NAME.concat("registerBookForm()"));
		
		String nextPage = "admin/book/admin/register_book_form";
		
		return nextPage;
		
	}
	
//	도서 등록 확인
	@SuppressWarnings("null")
	@PostMapping("/registerBookConfirm")
	public String registerBookConfirm(
			BookDto dto,
			@RequestParam("file") MultipartFile file) {
		
		System.out.println(CLASS_NAME.concat("registerBookConfirm()"));
		
		String nextPage = "admin/book/admin/register_book_ok";
		
//		save file
		if (!file.getOriginalFilename().equals("")) {
			
			String savedFileName = fileService.upload(file);
			
			if (savedFileName != null) {
				dto.setB_thumbnail(savedFileName);
			}
		}
		
//		to service
		int result = bookService.registerBookConfirm(dto);
		
		if (result == BookService.BOOK_ISBN_ALREADY_EXIST 
				||
			result == BookService.BOOK_REGISTER_FALL) 
			
			nextPage = "admin/book/admin/register_book_ng";
		
		return nextPage;
		
	}
	
	@GetMapping("/searchBookConfirm")
	public String searchBookConfirm(BookDto dto, Model model) {
		
		System.out.println(CLASS_NAME.concat("searchBookConfirm()"));
		
		String nextPage = "admin/book/admin/search_book";
		
		List<BookDto> bookDtos = 
				bookService.searchBookConfirm(dto.getB_name());
		
		model.addAttribute("bookDtos", bookDtos);
		
		return nextPage;
	}
	
	@GetMapping("/bookDetail")
	public ModelAndView bookDetail(@RequestParam int b_no, Model model) {
		
		System.out.println(CLASS_NAME.concat("searchBookConfirm()"));
		
		String nextPage = "admin/book/admin/book_detail";
		
		BookDto bookDto = bookService.bookDetail(b_no);
		
		ModelAndView modelAndView = new ModelAndView();
		modelAndView.setViewName(nextPage);
		modelAndView.addObject("bookDto", bookDto);
		
		return modelAndView;
		
	}
}
