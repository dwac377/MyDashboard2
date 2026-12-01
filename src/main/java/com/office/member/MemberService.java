package com.office.member;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class MemberService {

	final private MemberDao memberDao;
	
	public MemberService(MemberDao memberDao) {
		this.memberDao = memberDao;
		
	}

	public int signupConfirm(HttpServletRequest request, HttpServletResponse response) {
		
		String memId = request.getParameter("memId");
		String memPw = request.getParameter("memPw");
		String memMail = request.getParameter("memMail");
		String memPhone = request.getParameter("memPhone");
		
		boolean isMember = memberDao.isMember(memId);
		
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
		
		String memId = request.getParameter("memId");
		
		MemberDto selectedMemberDto = memberDao.selectMemberDtoByMemId(memId);
		
		request.setAttribute("selectedMemberDto", selectedMemberDto);
		
	}

	public int modify(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession(false);

	    if (session == null) {
	        System.out.println("SESSION IS NULL!!");
	        return 0;
	    }

	    String memId =
	        (String) session.getAttribute("signinedMemId");

	    System.out.println("SESSION MEM ID = " + memId);

	    if (memId == null || memId.isEmpty()) {
	        System.out.println("MEM ID IS NULL!!");
	        return 0;
	    }

	    String memPw = request.getParameter("memPw");
	    String memPwAgain = request.getParameter("memPw_again");
	    String memMail = request.getParameter("memMail");
	    String memPhone = request.getParameter("memPhone");

	    if (memPw == null || memPw.isEmpty()
	            || !memPw.equals(memPwAgain)) {

	        System.out.println("PASSWORD CHECK FAIL!!");
	        return 0;
	    }

	    MemberDto memberDto =
	        new MemberDto(memId, memPw, memMail, memPhone);

	    int result = memberDao.update(memberDto);

	    if (result > 0) {
	        System.out.println("[MemberService] MODIFY SUCCESS!!");
	    } else {
	        System.out.println("[MemberService] MODIFY FAIL!!");
	    }

	    return result;
		
	}
	
	public void deleteMemberDto(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();

	    String memId =
	        (String) session.getAttribute("signinedMemId");

	    System.out.println("DELETE FORM SESSION ID = "
	                       + session.getId());

	    System.out.println("DELETE FORM MEM ID = " + memId);

	    if (memId == null || memId.isEmpty()) {
	        System.out.println("MEM ID IS NULL!!");
	        return;
	    }

	    MemberDto selectedMemberDto =
	        memberDao.selectMember(memId);

	    request.setAttribute("selectedMemberDto", selectedMemberDto);
		
	}

	public int delete(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession(false);

	    if (session == null) {
	        System.out.println("DELETE SESSION IS NULL!!");
	        return 0;
	    }

	    System.out.println("DELETE SESSION ID = " + session.getId());

	    String memId =
	        (String) session.getAttribute("signinedMemId");

	    System.out.println("DELETE MEM ID = " + memId);

	    if (memId == null || memId.isEmpty()) {
	        System.out.println("MEM ID IS NULL!!");
	        return 0;
	    }

	    int result = memberDao.delete(memId);

	    if (result > 0) {
	        System.out.println("[MemberService] DELETE SUCCESS!!");
	    } else {
	        System.out.println("[MemberService] DELETE FAIL!!");
	    }

	    return result;
	}
	
}