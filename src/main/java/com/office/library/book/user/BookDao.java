package com.office.library.book.user;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class BookDao {
	
	final private String CLASS_NAME = "[BookDao]";
	final private JdbcTemplate jdbcTemplate;
	

}
