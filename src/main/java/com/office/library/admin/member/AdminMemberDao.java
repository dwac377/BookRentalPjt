package com.office.library.admin.member;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AdminMemberDao {
	
	
	
	final private String CLASS_NAME = "[AdminMemberDao] ";
	
	final private JdbcTemplate jdbcTemplate;
	
	@Autowired
	public AdminMemberDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

//	아이디 중복 확인
	public boolean isAdminMember(String a_m_id) {
		System.out.println(CLASS_NAME.concat("isAdminMember()"));
		
		int result = 1;
		
		String sql = "select count(*) "
					+ "from tbl_admin_member "
					+ "where a_m_id = ?";
		
		try {
			result = jdbcTemplate.queryForObject(sql, Integer.class, a_m_id);
			
		} catch (Exception e) {
			e.printStackTrace();
			
		}
		
		
		
		return result > 0 ? true : false;
	}
	
//	회원 가입
	public int insertAdminAccount(AdminMemberDto dto) {
		System.out.println(CLASS_NAME.concat("insertAdminAccount()"));
		
		int result = -1;
		
//		동적 쿼리 하는 법
		List<String> args = new ArrayList<String>();
		
		try {
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		String sql = "insert into tbl_admin_member(";
		if (dto.getA_m_id().equals("super admin") ) {
			sql += "a_m_approval, ";
			args.add("1");
		}
		
		sql += "a_m_id, ";
		args.add(dto.getA_m_id());
		
		sql += "a_m_pw, ";
		args.add(dto.getA_m_pw());
		
		sql += "a_m_name, ";
		args.add(dto.getA_m_name());
		
		sql += "a_m_gender, ";
		args.add(dto.getA_m_gender());
		
		sql += "a_m_part, ";
		args.add(dto.getA_m_part());
		
		sql += "a_m_position, ";
		args.add(dto.getA_m_position());
		
		sql += "a_m_mail, ";
		args.add(dto.getA_m_mail());
		
		sql += "a_m_phone) ";
		args.add(dto.getA_m_phone());
		
		if (dto.getA_m_id().equals("super admin")) {
			sql += "values(?,?,?,?,?,?,?,?,?)";
		} else {
			sql += "values(?,?,?,?,?,?,?,?)";
		}
		
		try {
			result = jdbcTemplate.update(sql, args.toArray());

			
		} catch (Exception e) {
			e.printStackTrace();
			
		}
			
		
		/*
		String sql = "insert into "
				+ "tbl_admin_member("
				+ "a_m_id, a_m_pw, a_m_name, a_m_gender, a_m_part, a_m_position, a_m_mail, a_m_phone) "
				+ "values(?,?,?,?,?,?,?,?)";
		
		
		try {
			result = jdbcTemplate.update(sql, 
										dto.getA_m_id(),
										dto.getA_m_pw(),
										dto.getA_m_name(),
										dto.getA_m_gender(),
										dto.getA_m_part(),
										dto.getA_m_position(),
										dto.getA_m_mail(),
										dto.getA_m_phone());

			
		} catch (Exception e) {
			e.printStackTrace();
			
		}
*/
		return result;
	}

}
