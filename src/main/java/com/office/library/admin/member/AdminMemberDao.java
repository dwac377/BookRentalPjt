package com.office.library.admin.member;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Repository;

/** SQL을 실행해 관리자 테이블을 읽고 쓴다. 조회한 행은 DTO로, 변경 결과는 처리한 행 수로 돌려준다. */
@Repository
public class AdminMemberDao {

	
	
	
	final private String CLASS_NAME = "[AdminMemberDao] ";
	
	final private JdbcTemplate jdbcTemplate;
	
	/**
	 * 스프링이 제공하는 JdbcTemplate을 보관한다. 이후 SQL의 자리표시에 값을 연결하고 실행하는 데 사용한다.
	 *
	 * @param jdbcTemplate 스프링이 데이터 소스에 연결해 둔 JDBC 도우미
	 */
	@Autowired
	public AdminMemberDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

//	아이디 중복 확인
	/**
	 * 입력 아이디에 해당하는 행 수를 조회해 하나 이상이면 true를 반환한다. 조회 예외가 발생하면 초기값 1이 남아 true가 된다.
	 *
	 * @param a_m_id 가입 폼에서 검사할 로그인 아이디
	 * @return 같은 아이디의 행이 있거나 조회에 실패하면 true, 조회 결과가 0이면 false
	 */
	public boolean isAdminMember(String a_m_id) {
		System.out.println(CLASS_NAME.concat("isAdminMember()"));
		
		int result = 1;
		
		// FROM이 대상 테이블을 정하고 WHERE가 아이디가 같은 행만 남긴다. COUNT(*)는 그 행 수를 한 행 한 열로 반환한다. 일치하는 행이 없어도 값은 0이다.
		String sql = "select count(*) "
					+ "from tbl_admin_member "
					+ "where a_m_id = ?";
		
		try {
			// queryForObject()는 단일 값을 읽는다. Integer.class는 반환 타입, a_m_id는 WHERE의 ?에 연결할 값이다.
			// 반환된 Integer는 왼쪽 int에 대입할 때 자동 언박싱된다.
			result = jdbcTemplate.queryForObject(sql, Integer.class, a_m_id);
			
		} catch (Exception e) {
			e.printStackTrace();
			
		}
		
		
		
		return result > 0 ? true : false;
	}
	
//	회원 가입
	/**
	 * 가입 정보를 INSERT 문의 열 순서에 맞춰 저장한다. 처리한 행 수를 반환하며, 실행에 실패하면 초기값 -1을 반환한다.
	 *
	 * @param dto 가입 폼의 값과 서비스에서 만든 비밀번호 해시를 담은 객체
	 * @return INSERT로 추가된 행 수. 예외가 발생하면 -1
	 */
	public int insertAdminAccount(AdminMemberDto dto) {
		System.out.println(CLASS_NAME.concat("insertAdminAccount()"));
		
		int result = -1;
		
//		동적 쿼리 작성, 가장 기본적인 쿼리 (어디서 무슨 작업을 할지)를 작성하고
//		조건에 따라 추가적인 쿼리문을 이어 붙인다.
		List<String> args = new ArrayList<String>();
		
		// INSERT INTO 뒤의 괄호에는 열 이름을, VALUES 뒤에는 각 열에 저장할 값을 같은 순서로 둔다.
		String sql = "insert into tbl_admin_member(";
//		super admin을 ID로 회원 가입하면 승인이 된 채로 회원 가입이 되게 만든다
		if (dto.getA_m_id().equals("super admin") ) {
			sql += "a_m_approval, ";
			// List.add()가 값을 맨 뒤에 붙인다. 이 분기에서는 승인 열이 맨 앞이므로 첫 번째 ?에 1이 연결된다.
			args.add("1");
		}
		
//		열 이름을 SQL에 더할 때마다 대응하는 DTO 값을 args의 같은 순번에 넣는다.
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
//			args.toArray()는 목록을 Object[]로 바꾼다. update()가 배열 순서대로 VALUES의 각 ?에 값을 바인딩하고 추가한 행 수를 반환한다.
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

	/**
	 * 아이디가 일치하고 승인된 계정을 조회한다. 결과 목록의 첫 DTO를 반환하며 목록이 비어 있으면 null을 반환한다.
	 *
	 * @param a_m_id 로그인 폼에서 받은 아이디
	 * @return 조건에 맞는 첫 번째 관리자. 조회된 행이 없거나 조회에 실패하면 null
	 */
	public AdminMemberDto selectAdminByAMid(String a_m_id) {
		System.out.println(CLASS_NAME.concat("selectAdminByAMid()"));
		
		// SELECT *는 선택된 행의 모든 열을 읽는다. AND 때문에 아이디 일치와 승인 값이 0보다 크다는 두 조건을 모두 만족해야 한다.
		String sql = "select * from tbl_admin_member "
				+ "where a_m_id = ? and a_m_approval > 0";
		
		List<AdminMemberDto> adminMemberDtos = new ArrayList<AdminMemberDto>();
		
		try {
//			익명 클래스 RowMapper
			// query()는 SQL을 실행하고 각 행을 mapRow()에 넘긴다. mapRow()가 반환한 DTO들을 모은 List가 왼쪽 변수에 들어간다.
			adminMemberDtos = jdbcTemplate.query(sql, new RowMapper<AdminMemberDto>() {

				/**
				 * 조회 결과의 현재 행에서 열 이름으로 값을 읽어 관리자 DTO 하나에 옮긴다. JdbcTemplate이 반환된 DTO들을 목록으로 모은다.
				 * <p>JdbcTemplate이 행마다 호출하므로 여기서 다시 rs.next()를 호출하면 한 행을 건너뛴다.</p>
				 *
				 * @param rs JdbcTemplate이 이미 현재 행으로 이동시킨 JDBC 조회 결과
				 * @param rowNum 0부터 시작하는 결과 행의 순번. 현재 구현은 열 이름으로 값을 읽는다
				 * @return 현재 한 행의 관리자 정보
				 * @throws SQLException 현재 행의 열을 읽는 중 JDBC 오류가 발생한 경우
				 */
				@Override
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
				}
				
			}, a_m_id);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		// size()로 결과 개수를 확인한 뒤 get(0)으로 첫 DTO를 꺼낸다. 빈 목록이면 null을 서비스에 돌려준다.
		return adminMemberDtos.size() > 0 ? adminMemberDtos.get(0) : null;
	}

	/**
	 * 관리자 목록 조회 SQL을 실행한다. 각 결과 행을 mapRow로 변환한 뒤 DTO 목록을 반환한다.
	 *
	 * @return 조회된 각 행을 변환한 DTO 목록. 행이 없거나 조회에 실패하면 빈 목록
	 */
	public List<AdminMemberDto> selectAdmins() {
		System.out.println(CLASS_NAME.concat("selectAdmins()"));
		
		// WHERE가 없어 전체 관리자 행을 읽는다. ORDER BY를 지정하지 않았으므로 목록 순서는 보장되지 않는다.
		String sql = "select * from tbl_admin_member";
		
		List<AdminMemberDto> adminMemberDtos = new ArrayList<AdminMemberDto>();
		
		try {
			
			// query()는 SQL을 실행하고 각 행을 mapRow()에 넘긴다. mapRow()가 반환한 DTO들을 모은 List가 왼쪽 변수에 들어간다.
			adminMemberDtos = jdbcTemplate.query(sql, new RowMapper<AdminMemberDto>() {

				/**
				 * 조회 결과의 현재 행에서 열 이름으로 값을 읽어 관리자 DTO 하나에 옮긴다. JdbcTemplate이 반환된 DTO들을 목록으로 모은다.
				 * <p>JdbcTemplate이 행마다 호출하므로 여기서 다시 rs.next()를 호출하면 한 행을 건너뛴다.</p>
				 *
				 * @param rs JdbcTemplate이 이미 현재 행으로 이동시킨 JDBC 조회 결과
				 * @param rowNum 0부터 시작하는 결과 행의 순번. 현재 구현은 열 이름으로 값을 읽는다
				 * @return 현재 한 행의 관리자 정보
				 * @throws SQLException 현재 행의 열을 읽는 중 JDBC 오류가 발생한 경우
				 */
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
				}});
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return adminMemberDtos;
	}

	/**
	 * 관리자 번호에 해당하는 행의 승인 값을 1로 바꾼다. 수정된 행 수를 반환하며 SQL 실행에 실패하면 -1을 반환한다.
	 *
	 * @param a_m_no 승인할 관리자 행을 식별하는 번호
	 * @return JDBC 드라이버가 보고한 갱신 행 수. 예외가 발생하면 -1
	 */
	public int updateAdminApproval(int a_m_no) {
		
		System.out.println(CLASS_NAME.concat("updateAdminApproval()"));
		
		// UPDATE는 기존 행을 수정한다. SET은 새 승인 값 1을, WHERE는 수정할 관리자 번호를 정한다.
		String sql = "update tbl_admin_member set a_m_approval = 1 where a_m_no = ?";
		
		int result = -1;
		
		try {
			
			// a_m_no를 WHERE의 ?에 연결한다. 반환되는 정수는 드라이버가 보고한 행 수이며 서비스가 승인 결과를 판단할 때 쓴다.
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
