package com.office.library.user.member;

import java.util.ArrayList;
import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class UserMemberDao {
	
	final private String CLASS_NAME = "[UserMemberDao]";
	
	final private JdbcTemplate jdbcTemplate;
	
//	public UserMemberDao(JdbcTemplate jdbcTemplate) {
//		this.jdbcTemplate = jdbcTemplate;
//	}

	public boolean isUserMember(String u_m_id) {
		String sql = "select count(*) from tbl_user_member "
				+ "where u_m_id =?";
		
		int result = -1;
		
		try {
			result = jdbcTemplate.queryForObject(sql, Integer.class, u_m_id);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return result > 0 ? true : false;
	}

	public int insertNewMember(UserMemberDto dto) {
		
		String sql = "insert into tbl_user_member("
				+ "u_m_id, "
				+ "u_m_pw, "
				+ "u_m_name, "
				+ "u_m_gender, "
				+ "u_m_mail, "
				+ "u_m_phone) values(?,?,?,?,?,?)";
		
		int result = -1;
		
		try {
			result = jdbcTemplate.update(sql, 
					dto.getU_m_id(),
					dto.getU_m_pw(),
					dto.getU_m_name(),
					dto.getU_m_gender(),
					dto.getU_m_mail(),
					dto.getU_m_phone());
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return 0;
	}

	public UserMemberDto selectUserByUMId(String u_m_id) {
		
		String sql = "select * from tbl_user_member where u_m_id = ?";
		
		List<UserMemberDto> userMemberDtos = new ArrayList<UserMemberDto>();
		
		try {
			
			RowMapper<UserMemberDto> rowMapper = 
					BeanPropertyRowMapper.newInstance(UserMemberDto.class);
			userMemberDtos = jdbcTemplate.query(sql, rowMapper, u_m_id);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return userMemberDtos.size() > 0 ? userMemberDtos.get(0) : null;
	}

}
