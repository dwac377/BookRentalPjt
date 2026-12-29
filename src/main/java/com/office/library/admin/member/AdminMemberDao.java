package com.office.library.admin.member;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Repository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class AdminMemberDao {

	
	
	
	final private String CLASS_NAME = "[AdminMemberDao] ";
	
	final private JdbcTemplate jdbcTemplate;
	
//	@Autowired
//	public AdminMemberDao(JdbcTemplate jdbcTemplate) {
//		this.jdbcTemplate = jdbcTemplate;
//	}

//	아이디 중복 확인
	public boolean isAdminMember(String a_m_id) {
		System.out.println(CLASS_NAME.concat("isAdminMember()"));
		
		int result = 1;
		
		String sql = "select count(*) "
					+ "from tbl_admin_member "
					+ "where a_m_id = ?";
		
		try {
//			jdbc템플릿중 qure는 CRUD에서 R을 즉 데이터를 조회할때 사용된다 이때
//			인자로 받는 첫 번째는 무조건 SQL문이 와야 한다. Integer.class 는 조회에 대한 결과 값을
//			정수로 받겠다는 의미이며 사용자 입력으로 받은 ID를 DB에서 조회에 일치하는 행의 개수를 반환한다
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
		
//		동적 쿼리 작성, 가장 기본적인 쿼리 (어디서 무슨 작업을 할지)를 작성하고
//		조건에 따라 추가적인 쿼리문을 이어 붙인다.
		List<String> args = new ArrayList<String>();
		
		String sql = "insert into tbl_admin_member(";
//		super admin을 ID로 회원 가입하면 승인이 된 채로 회원 가입이 되게 만든다
		if (dto.getA_m_id().equals("super admin") ) {
			sql += "a_m_approval, ";
			args.add("1");
		}
		
//		이어 붙일 SQL들 키 값에 DTO로 넘어온 사용자 입력을 붙인다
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
		
//		super admin의 경우 SQL을 통해 업데이트되는 값이 하나 더 많다
//		해당 조건에 따라 values를 다르게 설정하기 위한 조건문
		if (dto.getA_m_id().equals("super admin")) {
			sql += "values(?,?,?,?,?,?,?,?,?)";
		} else {
			sql += "values(?,?,?,?,?,?,?,?)";
		}
		
		try {
//			JDBC템플릿에서 업데이트는 R을 제외한 CRUD를 전부를 담당한다(데이터 수정)
//			args는 dto의 모든 값을 담은 리스트로 데이터들이 순서대로 values에 입력된다.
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

	public AdminMemberDto selectAdminByAMid(String a_m_id) {
		System.out.println(CLASS_NAME.concat("selectAdminByAMid()"));
		
		String sql = "select * from tbl_admin_member "
				+ "where a_m_id = ? and a_m_approval > 0";
		
		List<AdminMemberDto> adminMemberDtos = new ArrayList<AdminMemberDto>();
		
		try {
//			익명 클래스 RowMapper
			adminMemberDtos = jdbcTemplate.query(sql, new RowMapper<AdminMemberDto>() {

				@Override
				public AdminMemberDto mapRow(ResultSet rs, int rowNum) throws SQLException {
					
					AdminMemberDto dto = new AdminMemberDto();
					
					dto.setA_m_no(rs.getInt("a_m_no"));
					dto.setA_m_approval(rs.getInt("a_m_approval"));
					dto.setA_m_id(rs.getString("a_m_id"));
					dto.setA_m_pw(rs.getString("a_m_pw"));
					dto.setA_m_name(rs.getString("a_m_name"));
					dto.setA_m_gender(rs.getString("a_m_gender"));
					dto.setA_m_part(rs.getString("a_m_part"));
					dto.setA_m_position(rs.getString("a_m_position"));
					dto.setA_m_mail(rs.getString("a_m_mail"));
					dto.setA_m_phone(rs.getString("a_m_phone"));
					dto.setA_m_reg_date(rs.getString("a_m_reg_date"));
					dto.setA_m_mod_date(rs.getString("a_m_mod_date"));
					
					return dto;
				}
				
			}, a_m_id);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		return adminMemberDtos.size() > 0 ? adminMemberDtos.get(0) : null;
	}

	public List<AdminMemberDto> selectAdmins() {
		System.out.println(CLASS_NAME.concat("selectAdmins()"));
		
		String sql = "select * from tbl_admin_member";
		
		List<AdminMemberDto> adminMemberDtos = new ArrayList<AdminMemberDto>();
		
		try {
			
			adminMemberDtos = jdbcTemplate.query(sql, new RowMapper<AdminMemberDto>() {

				@Override
				@Nullable
				public AdminMemberDto mapRow(ResultSet rs, int rowNum) throws SQLException {
					AdminMemberDto dto = new AdminMemberDto();
					
					dto.setA_m_no(rs.getInt("a_m_no"));
					dto.setA_m_approval(rs.getInt("a_m_approval"));
					dto.setA_m_id(rs.getString("a_m_id"));
					dto.setA_m_pw(rs.getString("a_m_pw"));
					dto.setA_m_name(rs.getString("a_m_name"));
					dto.setA_m_gender(rs.getString("a_m_gender"));
					dto.setA_m_part(rs.getString("a_m_part"));
					dto.setA_m_position(rs.getString("a_m_position"));
					dto.setA_m_mail(rs.getString("a_m_mail"));
					dto.setA_m_phone(rs.getString("a_m_phone"));
					dto.setA_m_reg_date(rs.getString("a_m_reg_date"));
					dto.setA_m_mod_date(rs.getString("a_m_mod_date"));
					
					return dto;
				}});
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return adminMemberDtos;
	}

	public int updateAdminApproval(int a_m_no) {
		
		System.out.println(CLASS_NAME.concat("updateAdminApproval()"));
		
		String sql = "update tbl_admin_member set a_m_approval = 1 where a_m_no = ?";
		
		int result = -1;
		
		try {
			
			result = jdbcTemplate.update(sql, a_m_no);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return result;
	}

	public AdminMemberDto selectAdminMemberByAMid(String a_m_id) {
		
		System.out.println(CLASS_NAME.concat("selectAdminMemberByAMid()"));
		
		String sql = "select * from tbl_admin_member"
					+ " where a_m_id = ?";
		
		List<AdminMemberDto> adminMemberDtos = new Vector<AdminMemberDto>();
		
		try {
			
			adminMemberDtos = jdbcTemplate.query(sql, new RowMapper<AdminMemberDto>() {
				@Override
				@Nullable
				public AdminMemberDto mapRow(ResultSet rs, int rowNum) throws SQLException {
					AdminMemberDto dto = new AdminMemberDto();
					
					// 안쪽의 JDBC getInt()/getString()이 현재 행의 열 값을 읽고, 바깥쪽 DTO setter가 그 값을 자바 객체의 필드에 저장한다.
					dto.setA_m_no(rs.getInt("a_m_no"));
					dto.setA_m_approval(rs.getInt("a_m_approval"));
					dto.setA_m_id(rs.getString("a_m_id"));
					dto.setA_m_pw(rs.getString("a_m_pw"));
					dto.setA_m_name(rs.getString("a_m_name"));
					dto.setA_m_gender(rs.getString("a_m_gender"));
					dto.setA_m_part(rs.getString("a_m_part"));
					dto.setA_m_position(rs.getString("a_m_position"));
					dto.setA_m_mail(rs.getString("a_m_mail"));
					dto.setA_m_phone(rs.getString("a_m_phone"));
					dto.setA_m_reg_date(rs.getString("a_m_reg_date"));
					dto.setA_m_mod_date(rs.getString("a_m_mod_date"));
					
					return dto;
				}}, a_m_id);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return adminMemberDtos.size() > 0 ? adminMemberDtos.get(0) : null;
	}

	public int updateMemberByAMNo(AdminMemberDto dto) {
		System.out.println(CLASS_NAME.concat("updateMemberByAMNo()"));
		
		int result = -1;
		
		String sql = "update tbl_admin_member "
				+ "set "
				+ "a_m_pw = ?, "
				+ "a_m_name = ?, "
				+ "a_m_gender = ?, "
				+ "a_m_part = ?, "
				+ "a_m_position = ?, "
				+ "a_m_mail = ?, "
				+ "a_m_phone = ? "
				+ "where "
				+ "a_m_no = ?";
		
		try {
				result = jdbcTemplate.update(sql, 
					dto.getA_m_pw(),
					dto.getA_m_name(),
					dto.getA_m_gender(),
					dto.getA_m_part(),
					dto.getA_m_position(),
					dto.getA_m_mail(),
					dto.getA_m_phone(),
					dto.getA_m_no());
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return result;
	}

	public AdminMemberDto selectAdminMidAndMNameAndMMail(String a_m_id, String a_m_name, String a_m_mail) {
		
		System.out.println(CLASS_NAME.concat("selectAdminMidAndMNameAndMMail()"));
		
		String sql = "select * from "
				+ "tbl_admin_member "
				+ "where "
				+ "a_m_id = ? "
				+ "and "
				+ "a_m_name = ? "
				+ "and "
				+ "a_m_mail = ?";
		
			List<AdminMemberDto> adminMemberDtos = new Vector<AdminMemberDto>();
		
		try {
			
			adminMemberDtos = jdbcTemplate.query(sql, new RowMapper<AdminMemberDto>() {
				@Override
				@Nullable
				public AdminMemberDto mapRow(ResultSet rs, int rowNum) throws SQLException {
					AdminMemberDto dto = new AdminMemberDto();
					
					// 안쪽의 JDBC getInt()/getString()이 현재 행의 열 값을 읽고, 바깥쪽 DTO setter가 그 값을 자바 객체의 필드에 저장한다.
					dto.setA_m_no(rs.getInt("a_m_no"));
					dto.setA_m_approval(rs.getInt("a_m_approval"));
					dto.setA_m_id(rs.getString("a_m_id"));
					dto.setA_m_pw(rs.getString("a_m_pw"));
					dto.setA_m_name(rs.getString("a_m_name"));
					dto.setA_m_gender(rs.getString("a_m_gender"));
					dto.setA_m_part(rs.getString("a_m_part"));
					dto.setA_m_position(rs.getString("a_m_position"));
					dto.setA_m_mail(rs.getString("a_m_mail"));
					dto.setA_m_phone(rs.getString("a_m_phone"));
					dto.setA_m_reg_date(rs.getString("a_m_reg_date"));
					dto.setA_m_mod_date(rs.getString("a_m_mod_date"));
					
					return dto;
				}}, a_m_id, a_m_name, a_m_mail);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return adminMemberDtos.size() > 0 ? adminMemberDtos.get(0) : null;
	}

	public int updatePassword(String a_m_id, String encodedNewPassword) {
		
		System.out.println(CLASS_NAME.concat("updatePassword()"));
		
		String sql = "update tbl_admin_member"
				+ " set "
				+ "a_m_pw = ? "
				+ "where"
				+ " a_m_id = ?";
		int result = -1;
		
		try {
			
			result = jdbcTemplate.update(sql, encodedNewPassword, a_m_id);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return result;
	}

}
