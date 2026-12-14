package com.office.library.admin.member;

import java.security.SecureRandom;
import java.util.Date;
import java.util.List;

import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.mail.javamail.MimeMessagePreparator;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/** 아이디 중복과 비밀번호 일치를 판단한다. 회원 정보를 읽거나 저장할 때는 DAO를 호출한다. */
@Service
public class AdminMemberService {
	
	final private String CLASS_NAME = "[AdminMemberService] ";

	final private AdminMemberDao adminMemberDao;
	final private PasswordEncoder passwordEncoder;
	
	final static int CRATE_ADMIN_ACCOUNT_SUCCESS = 0;
	final static int CRATE_ADMIN_ACCOUNT_FALL = 1;
	final static int IS_ALREADY_EXIST = -1;
	
	final private JavaMailSenderImpl impl;
	
	/**
	 * 스프링에서 관리자 DAO와 비밀번호 인코더를 받는다. 각각 데이터 저장·조회와 비밀번호 해시 처리를 담당한다.
	 *
	 * @param adminMemberDao 계정을 조회하고 저장할 DAO
	 * @param passwordEncoder 설정에서 주입한 BCrypt 비밀번호 인코더
	 */
	@Autowired
	public AdminMemberService(AdminMemberDao adminMemberDao,
				PasswordEncoder passwordEncoder,
				JavaMailSenderImpl impl) {
		
		this.adminMemberDao = adminMemberDao;
		this.passwordEncoder = passwordEncoder;
		this.impl = impl;
	}
	
	
	/**
	 * 아이디가 이미 있는지 검사한다. 새 아이디이면 비밀번호 해시를 DTO에 넣어 저장하고, 중복·저장 성공·실패를 구분하는 결과 코드를 돌려준다.
	 *
	 * @param dto 폼에서 채운 계정 정보. 저장하기 전에 비밀번호 필드를 해시로 바꾼다
	 * @return 가입 성공은 0, 저장 실패는 1, 중복으로 판단하면 -1
	 */
	public int createAccountConfirm(AdminMemberDto dto) {
		
		boolean isMember = adminMemberDao.isAdminMember(dto.getA_m_id());
		
		System.out.println(CLASS_NAME.concat("createAccountConfirm()"));
		
		int result = 0;
		
		if (!isMember) {
			
			// encode()는 입력 비밀번호와 매번 새로 생성하는 솔트를 이용해 저장할 BCrypt 해시를 만든다.
			String encodedPassword = passwordEncoder.encode(dto.getA_m_pw());
			// DAO는 같은 DTO의 getA_m_pw()를 읽으므로 데이터베이스에는 해시 문자열이 전달된다.
			dto.setA_m_pw(encodedPassword);
			
			result = adminMemberDao.insertAdminAccount(dto);
			
			// DAO의 행 수를 서비스의 처리 결과로 해석한다.
			if (result > 0) {
				System.out.println("crate admin account success");
				return CRATE_ADMIN_ACCOUNT_SUCCESS;
			} else {
				System.out.println("crate admin account fall");
				return CRATE_ADMIN_ACCOUNT_FALL;
			}
		} else {
			System.out.println("id is already exist");
			return IS_ALREADY_EXIST;
		}
		
	}


	/**
	 * 승인된 계정을 아이디로 조회한다. 입력 비밀번호와 저장된 해시가 일치하면 아이디를 반환하고, 계정이 없거나 일치하지 않으면 null을 반환한다.
	 *
	 * @param dto 로그인할 아이디와 사용자가 입력한 비밀번호
	 * @return 인증에 성공한 아이디. 승인된 계정을 찾지 못하거나 비밀번호가 다르면 null
	 */
	public String loginConfirm(AdminMemberDto dto) {
		System.out.println(CLASS_NAME.concat("loginConfirm()"));
		
		AdminMemberDto selectedAdinMemberDto = 
				adminMemberDao.selectAdminByAMid(dto.getA_m_id());
		
		// 계정을 찾은 경우에만 && 오른쪽을 평가한다. matches(입력 비밀번호, 저장된 해시)가 일치 여부를 boolean으로 돌려준다.
		if (selectedAdinMemberDto != null 
				&&
				passwordEncoder.matches(
						dto.getA_m_pw(),selectedAdinMemberDto.getA_m_pw())) {
				
				System.out.println(CLASS_NAME.concat("login success"));
				
				return selectedAdinMemberDto.getA_m_id();
			
		} else {
			
			System.out.println(CLASS_NAME.concat("login fall"));
			return null;
		}
		
	}


	/**
	 * DAO가 읽은 관리자 목록을 컨트롤러에 돌려준다. 목록의 각 DTO는 관리자 한 명이다.
	 *
	 * @return 관리자 목록 화면에 전달할 DTO 목록
	 */
	public List<AdminMemberDto> listupAdmin() {
		System.out.println(CLASS_NAME.concat("listupAdmin()"));
		
		List<AdminMemberDto> adminMemberDtos = adminMemberDao.selectAdmins();
		return adminMemberDtos;
	}


	/**
	 * 관리자 번호로 승인 상태 갱신을 요청한다. DAO 호출 결과를 이 메서드의 반환값으로 전달하지는 않는다.
	 *
	 * @param a_m_no 승인할 계정의 관리자 번호
	 */
	public void setAdminApproval(int a_m_no) {
		
		System.out.println(CLASS_NAME.concat("setAdminApproval()"));
		
		int result = adminMemberDao.updateAdminApproval(a_m_no);
		
		// DAO의 행 수를 서비스의 처리 결과로 해석한다.
		if (result > 0) {
			System.out.println("관리자 권한 승인 완료");
		} else {
			System.out.println("관리자 권한 승인 실패");
		}
		
	}


	public AdminMemberDto midifyAccountForm(String a_m_id) {
		
		System.out.println(CLASS_NAME.concat("midifyAccountForm()"));
		
		AdminMemberDto selectedAdminMembetDto =
				adminMemberDao.selectAdminMemberByAMid(a_m_id);
		
		return selectedAdminMembetDto;
	}


	public int modifyAccountConfirm(AdminMemberDto dto) {
		System.out.println(CLASS_NAME.concat("modifyAccountConfirm()"));
		
//		비밀번호 암호화
		String encodedPassword = passwordEncoder.encode(dto.getA_m_pw());
		dto.setA_m_pw(encodedPassword);
		
		return adminMemberDao.updateMemberByAMNo(dto);
	}


	public int findPasswordConfirm(AdminMemberDto dto) {
		
		System.out.println(CLASS_NAME.concat("findPasswordConfirm()"));
		
//		1. ID, NAME, MAIL을 통해 인증(authentication)
		AdminMemberDto authenticationMemberDto = 
				adminMemberDao.selectAdminMidAndMNameAndMMail(
											dto.getA_m_id(),
											dto.getA_m_name(),
											dto.getA_m_mail());
		int result = -1;
		
//		2. 새 비밀번호 생성 및 db 저장
		if (authenticationMemberDto != null) {

			String newPassword = createNewPassword();
			result = adminMemberDao.updatePassword(dto.getA_m_id(), 
								passwordEncoder.encode(newPassword));
			
			if (result > 0) {
				
				sebdVewPasswordByMail(authenticationMemberDto.getA_m_mail(), newPassword);
			}
			
			
		} 
		


		
//		4. 사용자한테 새 비번 메일 전송
		
		return result;
	}
	
	private String createNewPassword() {
		
		System.out.println(CLASS_NAME.concat("createNewPassword()"));
		
		char[] chars = new char[] {
				'1', '2', '3', '4', '5', '6', '7', '8', '9',
				'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M',
				'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z',
				'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm',
				'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'
		};
		
		
		StringBuffer stringBuffer = new StringBuffer();
//		난수 생성
		SecureRandom random = new SecureRandom();
		random.setSeed(new Date().getTime());
		
		int index = 0;
		int length = chars.length;
		
		for (int i = 0; i < 8; i++) {
			
			index = random.nextInt(length);
			if (index % 2 == 0) {
//				만약 짝수라면 생성된 난수 대문자로 변환
				stringBuffer.append(String.valueOf(chars[index]).toUpperCase());
			} else {
//				홀수라면 소수 변환
				stringBuffer.append(String.valueOf(chars[index]).toLowerCase());
			}
			
		}
		
		return stringBuffer.toString();
	}
	
	private void sebdVewPasswordByMail(String toMailAddr, String newPassword) {
		
		System.out.println(CLASS_NAME.concat("sebdVewPasswordByMail()"));
		
		final MimeMessagePreparator mimeMessagePreparator = new MimeMessagePreparator() {
//	         익명 클래스
	         @Override
	         public void prepare(MimeMessage mimeMessage) throws Exception {
	            final MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
	            mimeMessageHelper.setTo("thdxovud321@gmail.com");
//	            mimeMessageHelper.setTo(toMailAddr);
	            mimeMessageHelper.setSubject("[한국 도서관] 새 비밀번호 안내입니다.");
	            mimeMessageHelper.setText("새 비밀번호 : " + newPassword, true);
	            
	         }
	         
	      };
		impl.send(mimeMessagePreparator);
	}

}
