package com.office.library.book.user;

import java.util.List;

import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;

import com.office.library.book.BookDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookService {
	
	final private String CLASS_NAME = "[BookService]";
	final private BookDao bookDao;
	
	public List<BookDto> searchBookConfirm(BookDto dto) {
		System.out.println(CLASS_NAME.concat("searchBookConfirm()"));	
		
		return bookDao.selectBooksBySearch(dto.getB_name());
	}

	public BookDto bookDetail(int b_no) {
		System.out.println(CLASS_NAME.concat("searchBookConfirm()"));
		
		return bookDao.selectBookByBno(b_no);
	}

	public int rentalBookConfirm(int b_no, int u_m_no) {
		System.out.println(CLASS_NAME.concat("rentalBookConfirm()"));
		
//		tbl_rental_book : insert
		int result = bookDao.insertRentalBook(b_no, u_m_no);
		
		if (result > 0) 
			result = bookDao.updateBookRentalAble(b_no);
		
		
		return result;
	}
	
}
