package com.office.library.book.admin;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.office.library.admin.AdminHomeController;
import com.office.library.book.BookDto;
import com.office.library.book.admin.util.UploadFileService;

import lombok.RequiredArgsConstructor;

//@Controller("admin.BookController")
@Controller
@RequestMapping("/book/admin")
@RequiredArgsConstructor
public class BookController {

	
	final private BookService bookService;
	final private String CLASS_NAME = "[BookController]";
	final private UploadFileService fileService;
	
//	@Autowired
//	public BookController(BookService bookService, UploadFileService fileService) {
//		this.bookService = bookService;
//		this.fileService = fileService;
//	}
	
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
	
	@GetMapping("/modifyBookForm")
	public String modifyBookForm(
			@RequestParam int b_no, 
			Model model,
			HttpSession session) {
		System.out.println(CLASS_NAME.concat("modifyBookForm()"));
		
		String nextPage = "admin/book/admin/modify_book_form";
		
		Object object = session.getAttribute("signInedAdminMemberId");
		
		if (object == null) 
			return "redirect:/admin/member/loginForm";
		
		
		BookDto bookDto = bookService.modifyBookForm(b_no);
		
		model.addAttribute("bookDto", bookDto);
		
		return nextPage;
		
	}

	
	
	@SuppressWarnings("null")
	@PostMapping("/modifyBookConfirm")
	public String modifyBookConfirm(
			BookDto dto,
			@RequestParam("file") MultipartFile file) {
		
		System.out.println(CLASS_NAME.concat("modifyBookConfirm()"));
		
		String nextPage = "admin/book/admin/modify_book_ok";
		
//		save file
		if (!file.getOriginalFilename().equals("")) {			
			String savedFileName = fileService.upload(file);
			
			if (savedFileName != null) {
				dto.setB_thumbnail(savedFileName);
			}
		}
		
//		to service
		int result = bookService.modifyBookConfirm(dto);
		
		if (result == BookService.BOOK_MODIFY_FALL) 			
			nextPage = "admin/book/admin/modify_book_ng";
		
		
		
		return nextPage;
	}
	
	@GetMapping("/deleteBookConfirm")
	public String deleteBookConfirm(
			HttpSession session,
			@RequestParam int b_no) {
		
		System.out.println(CLASS_NAME.concat("deleteBookConfirm()"));
		
		System.out.println("b_no:" + b_no);
		
		Object object = session.getAttribute("signInedAdminMemberId");
		
		if (object == null) 
			return "redirect:/admin/member/loginForm";
		
		int result = bookService.deleteBookConfirm(b_no);
		
		if (result > 0) {
			String nextPage = "admin/book/admin/delete_book_ok";
			return nextPage;
		}
		
		String nextPage = "admin/book/admin/delete_book_ng";
		
		return nextPage;
	}
	
	@GetMapping("/getAllBooks")
	public String getAllBooks(Model model) {
		System.out.println(CLASS_NAME.concat("getAllBooks()"));
		
		String nextPage = "admin/book/admin/full_list_of_books";
		
		List<BookDto> bookDtos = bookService.getAllBooks();
		model.addAttribute("bookDtos", bookDtos);
		
		return nextPage;
		
	}
}
