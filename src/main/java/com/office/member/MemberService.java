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
		
//        int memNo = Integer.parseInt(request.getParameter("MemNo"));
		String memId = request.getParameter("memId");
		
		MemberDto selectedMemberDto = memberDao.selectMemberDtoByMemId(memId);
		
		request.setAttribute("selectedMemberDto", selectedMemberDto);
		
	}

	public int modify(HttpServletRequest request, HttpServletResponse response) {
		
//		int MemNo = Integer.parseInt(request.getParameter("memNo"));
		String memId = request.getParameter("memId");
		String memPw = request.getParameter("memPw");
		String memMail = request.getParameter("memMail");
		String memPhone = request.getParameter("memPhone");
		
		MemberDto memberDto = new MemberDto(memId, memPw, memMail, memPhone);
		
		memberDto.setMemId(memId);
		
		int result = memberDao.update(memberDto);
		
		if (result > 0) {
			System.out.println("[MemberService] MODIFY SUCCESS!!");
			
		} else {
			System.out.println("[MemberService] MODIFY FAIL!!");
			
		}
		
		return result;
		
	}

	public void deleteMemberDto(HttpServletRequest request, HttpServletResponse response) {
		
		String memId = request.getParameter("memId");
		
		int deletedMemberDto = memberDao.deleteMemberDtoByMemId(memId);
		
		request.setAttribute("deletedMemberDto", deletedMemberDto);
	}
	
}