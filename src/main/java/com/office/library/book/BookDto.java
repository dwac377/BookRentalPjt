package com.office.library.book;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookDto {
	
	int b_no;
	String b_thumbnail;
	String b_name;
	String b_author;
	String b_publisher;
	String b_publish_year;
	String b_isbn;
	String b_call_number;
	int b_rental_able;
	String b_reg_date;
	String b_mod_date;

	public String getRentalStatusLabel() {
		return b_rental_able == 1 ? "대출 가능" : "대출 불가";
	}

}
