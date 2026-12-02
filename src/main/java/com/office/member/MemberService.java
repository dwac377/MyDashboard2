package com.office.member;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class MemberService {

	final private MemberDao memberDao;
	
	public MemberService(MemberDao memberDao) {
		this.memberDao = memberDao;
		
	}

	public int signupConfirm(HttpServletRequest request, HttpServletResponse response) {
		
		String memId = request.getParameter("memId");
		String memPw = request.getParameter("memPw");
		String memPwAgain = request.getParameter("memPw_again");
		String memMail = request.getParameter("memMail");
		String memPhone = request.getParameter("memPhone");
		
		boolean isMember = memberDao.isMember(memId);
		if (memPw == null || !memPw.equals(memPwAgain)) {
		    return 0;
		}
		
		int result = 0;
		if (!isMember) {
			result = memberDao.insertNewMember(
					new MemberDto(memId, memPw, memMail, memPhone));
			
			if (result > 0) {
				System.out.println("[MemberService] SIGNUP SUCCESS!!");
				
			} else {
				System.out.println("[MemberService] SIGNUP FAIL!!");
				
			}
			
		} else {
			result = 0;
			
		}
		
		return result;
		
	}

	public String signinConfirm(HttpServletRequest request, HttpServletResponse response) {
		
		String memId = request.getParameter("memId");
		String memPw = request.getParameter("memPw");
		
		MemberDto selectedMemberDto = memberDao.selectMemberDtoByMemId(memId);
		
		if (selectedMemberDto != null && selectedMemberDto.getMemPw().equals(memPw)) {
			System.out.println("[MemberService] SIGNIN SUCCESS!!");

			return memId;
			
		} 
		
		return null;
		
	}

	public void selectMemberDto(HttpServletRequest request, HttpServletResponse response) {
		
		String memId = (String) request.getAttribute("signinedMemId");

	    MemberDto selectedMemberDto = memberDao.selectMemberDtoByMemId(memId);

	    request.setAttribute("selectedMemberDto", selectedMemberDto);
		
	}

	public int modify(HttpServletRequest request, HttpServletResponse response) {

		String memId = (String) request.getAttribute("signinedMemId");
		
		String memPw = request.getParameter("memPw");
		String memPwAgain = request.getParameter("memPw_again");
		String memMail = request.getParameter("memMail");
		String memPhone = request.getParameter("memPhone");
		
		if (memPw == null || memPw.isEmpty() ||
			    !memPw.equals(memPwAgain)) {
			    return 0;
			}
		
		MemberDto memberDto = new MemberDto(memId, memPw, memMail, memPhone);
		
		int result = memberDao.update(memberDto);
		
		if (result > 0) {
			System.out.println("[MemberService] MODIFY SUCCESS!!");
			
		} else {
			System.out.println("[MemberService] MODIFY FAIL!!");
			
		}
		
		return result;
		
	}

	public void deleteMemberDto(HttpServletRequest request, HttpServletResponse response) {
		
		String memId = (String) request.getAttribute("signinedMemId");

	    MemberDto deletedMemberDto = memberDao.selectMemberDtoByMemId(memId);

	    request.setAttribute("deletedMemberDto", deletedMemberDto);
	}

	public int delete(HttpServletRequest request, HttpServletResponse response) {
		
	    String memId = (String) request.getAttribute("signinedMemId");

	    int result = memberDao.deleteMemberDtoByMemId(memId);

	    if (result > 0) {
	        System.out.println("[MemberService] DELETE SUCCESS!!");
	    } else {
	        System.out.println("[MemberService] DELETE FAIL!!");
	    }
	    
	    return result;
	}
	
}