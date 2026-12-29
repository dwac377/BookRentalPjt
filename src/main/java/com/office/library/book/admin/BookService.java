package com.office.library.book.admin;

import java.util.List;

import org.springframework.stereotype.Service;

import com.office.library.book.BookDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookService {
	
	final private String CLASS_NAME = "[BookService]";
	final private BookDao bookDao;
	
	final static public int BOOK_ISBN_ALREADY_EXIST = 0;
	final static public int BOOK_REGISTER_SUCCES = 1;
	final static public int BOOK_REGISTER_FALL = -1;
	
	final static public int BOOK_MODIFY_SUCCES = 1;
	final static public int BOOK_MODIFY_FALL = 0;
	
//	@Autowired
//	public BookService(BookDao bookDao) {
//		this.bookDao = bookDao;
//	}

	public int registerBookConfirm(BookDto dto) {
		
		System.out.println(CLASS_NAME.concat("registerBookConfirm()"));
		
		boolean isISBN = bookDao.isISBN(dto.getB_isbn());
		
		if (!isISBN) {
			int result = bookDao.insertNewBook(dto);
			
			if (result > 0) {
				System.out.println(CLASS_NAME.concat("도서 등록 성공"));
				return BOOK_REGISTER_SUCCES;
			} else {
				System.out.println(CLASS_NAME.concat("도서 등록 실패"));
				return BOOK_REGISTER_FALL;
			}
			
		} else {
			return BOOK_ISBN_ALREADY_EXIST;
		}
		
	}

	public List<BookDto> searchBookConfirm(String b_name) {
		System.out.println(CLASS_NAME.concat("searchBookConfirm()"));
		
		return bookDao.selectBooksByBName(b_name);
	}

	public BookDto bookDetail(int b_no) {
		
		System.out.println(CLASS_NAME.concat("bookDetail()"));		
		
		return bookDao.selectBookByBNo(b_no);
	}

	public BookDto modifyBookForm(int b_no) {
		System.out.println(CLASS_NAME.concat("modifyBookForm()"));
		
		return bookDao.selectBookByBNo(b_no);
		
	}

	public int modifyBookConfirm(BookDto dto) {
		System.out.println(CLASS_NAME.concat("modifyBookConfirm()"));	
		
		return bookDao.updateBook(dto);
	}

	public int deleteBookConfirm(int b_no) {
		System.out.println(CLASS_NAME.concat("deleteBookConfirm()"));
		
		return bookDao.deleteBookByBNo(b_no);
	}

	public List<BookDto> getAllBooks() {
		System.out.println(CLASS_NAME.concat("getAllBooks()"));
		
		return bookDao.selectAllBooks();
	}




}
