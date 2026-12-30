package com.office.library.book.user;

import java.util.ArrayList;
import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.office.library.book.BookDto;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class BookDao {
	
	final private String CLASS_NAME = "[BookDao]";
	final private JdbcTemplate jdbcTemplate;
	
	public List<BookDto> selectBooksBySearch(String b_name) {
		
		System.out.println(CLASS_NAME.concat("selectBooksBySearch()"));	
		
		String sql = "select * from "
				+ "tbl_book "
				+ "where "
				+ "b_name like ? "
				+ "order by "
				+ "b_no desc";
		
		List<BookDto> bookDtos = null;
		
		try {
			RowMapper<BookDto> rowMapper = 
					BeanPropertyRowMapper.newInstance(BookDto.class);
			
			bookDtos = jdbcTemplate.query(sql,
												rowMapper,
												"%" + b_name + "%");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return bookDtos;
	}

	public BookDto selectBookByBno(int b_no) {
		
		System.out.println(CLASS_NAME.concat("selectBookByBno()"));	
		
		String sql = "select * from tbl_book "
						+ "where b_no = ?";
		
		List<BookDto> bookDtos = null;
		
		try {
			
			RowMapper<BookDto> rowMapper = 
					BeanPropertyRowMapper.newInstance(BookDto.class);
			
			bookDtos = jdbcTemplate.query(sql, rowMapper, b_no);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bookDtos.size() > 0 ? bookDtos.get(0) : null;
	}

	public int insertRentalBook(int b_no, int u_m_no) {
		System.out.println(CLASS_NAME.concat("rentalBookConfirm()"));
		
		String sql = "insert into"
					+ " tbl_rental_book(b_no, u_m_no)"
					+ " values(?,?)";
		
		int result = -1;
		
		try {
			
			result = jdbcTemplate.update(sql, b_no, u_m_no);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return result;
	}

	public int updateBookRentalAble(int b_no) {
		System.out.println(CLASS_NAME.concat("updateBookRentalAble()"));
		
		String sql = "update tbl_book "
						+ "set b_rental_able = 0 "
						+ "where b_no = ?";
		
		int result = -1;
		
		try {
			
			result = jdbcTemplate.update(sql, b_no);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return result;
	}
	

}
