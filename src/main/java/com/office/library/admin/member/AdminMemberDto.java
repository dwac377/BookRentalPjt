package com.office.library.admin.member;

/** 관리자 한 명의 정보를 담는다. 폼 입력을 받을 때와 데이터베이스에서 읽은 한 행을 전달할 때 같은 타입을 사용한다. */
public class AdminMemberDto {
	
	private int a_m_no;
	private int a_m_approval;
	private String a_m_id;
	private String a_m_pw;
	private String a_m_name;
	private String a_m_gender;
	private String a_m_part;
	private String a_m_position;
	private String a_m_mail;
	private String a_m_phone;
	private String a_m_reg_date;
	private String a_m_mod_date;
	
	/** 가입 양식에서 받은 계정 정보와 연락처를 한 DTO에 담는다. */
	public AdminMemberDto(String a_m_id, String a_m_pw, String a_m_name, String a_m_gender, String a_m_part,
			String a_m_position, String a_m_mail, String a_m_phone) {
		super();
		this.a_m_id = a_m_id;
		this.a_m_pw = a_m_pw;
		this.a_m_name = a_m_name;
		this.a_m_gender = a_m_gender;
		this.a_m_part = a_m_part;
		this.a_m_position = a_m_position;
		this.a_m_mail = a_m_mail;
		this.a_m_phone = a_m_phone;
	}
	
	
	
	/** 로그인에 사용할 아이디와 비밀번호로 DTO를 만든다. */
	public AdminMemberDto(String a_m_id, String a_m_pw) {
		super();
		this.a_m_id = a_m_id;
		this.a_m_pw = a_m_pw;
	}



	/** 빈 DTO를 만든다. 폼의 name이 a_m_id이면 스프링이 setA_m_id()로 입력값을 채운다. JDBC 행 매퍼도 이 생성자로 시작한다. */
	public AdminMemberDto() {
		// TODO Auto-generated constructor stub
	}
	
	/** 이 DTO에 담긴 관리자 번호 값을 반환한다. */
	public int getA_m_no() {
		return a_m_no;
	}
	/** 전달받은 값을 이 DTO의 관리자 번호 필드에 저장한다. */
	public void setA_m_no(int a_m_no) {
		this.a_m_no = a_m_no;
	}
	/** 이 DTO에 담긴 승인 상태 값을 반환한다. */
	public int getA_m_approval() {
		return a_m_approval;
	}
	/** 전달받은 값을 이 DTO의 승인 상태 필드에 저장한다. */
	public void setA_m_approval(int a_m_approval) {
		this.a_m_approval = a_m_approval;
	}
	/** 이 DTO에 담긴 로그인 아이디 값을 반환한다. */
	public String getA_m_id() {
		return a_m_id;
	}
	/** 전달받은 값을 이 DTO의 로그인 아이디 필드에 저장한다. */
	public void setA_m_id(String a_m_id) {
		this.a_m_id = a_m_id;
	}
	/** 이 DTO의 비밀번호를 읽는다. 로그인 폼에서 받은 DTO에는 입력값, DB에서 조회한 DTO에는 저장된 해시가 들어 있다. */
	public String getA_m_pw() {
		return a_m_pw;
	}
	/** 비밀번호 필드를 설정한다. 가입 서비스는 encode()의 반환값으로 이 필드를 갱신한다. */
	public void setA_m_pw(String a_m_pw) {
		this.a_m_pw = a_m_pw;
	}
	/** 이 DTO에 담긴 관리자 이름 값을 반환한다. */
	public String getA_m_name() {
		return a_m_name;
	}
	/** 전달받은 값을 이 DTO의 관리자 이름 필드에 저장한다. */
	public void setA_m_name(String a_m_name) {
		this.a_m_name = a_m_name;
	}
	/** 이 DTO에 담긴 성별 값을 반환한다. */
	public String getA_m_gender() {
		return a_m_gender;
	}
	/** 전달받은 값을 이 DTO의 성별 필드에 저장한다. */
	public void setA_m_gender(String a_m_gender) {
		this.a_m_gender = a_m_gender;
	}
	/** 이 DTO에 담긴 부서 값을 반환한다. */
	public String getA_m_part() {
		return a_m_part;
	}
	/** 전달받은 값을 이 DTO의 부서 필드에 저장한다. */
	public void setA_m_part(String a_m_part) {
		this.a_m_part = a_m_part;
	}
	/** 이 DTO에 담긴 직책 값을 반환한다. */
	public String getA_m_position() {
		return a_m_position;
	}
	/** 전달받은 값을 이 DTO의 직책 필드에 저장한다. */
	public void setA_m_position(String a_m_position) {
		this.a_m_position = a_m_position;
	}
	/** 이 DTO에 담긴 이메일 주소 값을 반환한다. */
	public String getA_m_mail() {
		return a_m_mail;
	}
	/** 전달받은 값을 이 DTO의 이메일 주소 필드에 저장한다. */
	public void setA_m_mail(String a_m_mail) {
		this.a_m_mail = a_m_mail;
	}
	/** 이 DTO에 담긴 연락처 값을 반환한다. */
	public String getA_m_phone() {
		return a_m_phone;
	}
	/** 전달받은 값을 이 DTO의 연락처 필드에 저장한다. */
	public void setA_m_phone(String a_m_phone) {
		this.a_m_phone = a_m_phone;
	}
	/** 이 DTO에 담긴 등록 일시 값을 반환한다. */
	public String getA_m_reg_date() {
		return a_m_reg_date;
	}
	/** 전달받은 값을 이 DTO의 등록 일시 필드에 저장한다. */
	public void setA_m_reg_date(String a_m_reg_date) {
		this.a_m_reg_date = a_m_reg_date;
	}
	/** 이 DTO에 담긴 수정 일시 값을 반환한다. */
	public String getA_m_mod_date() {
		return a_m_mod_date;
	}
	/** 전달받은 값을 이 DTO의 수정 일시 필드에 저장한다. */
	public void setA_m_mod_date(String a_m_mod_date) {
		this.a_m_mod_date = a_m_mod_date;
	}
	
	

}
