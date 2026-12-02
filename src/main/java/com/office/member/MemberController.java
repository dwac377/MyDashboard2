package com.office.member;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("*.mem")
public class MemberController extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public MemberController() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String requestURI = request.getRequestURI();
		String contextPath = request.getContextPath();
		String command = requestURI.substring(contextPath.length());
		
		MemberService memberService = null;
		String nextPage = null;
		
		switch (command) {
		case "/signup_form.mem":		
			
			nextPage = generateView("signup_form");
			
			break;
			
		case "/signup_confirm.mem":		
			
			memberService = new MemberService(new MemberDao());
			int resultForSignupConfirm = memberService.signupConfirm(request, response);
			
			System.out.println("회원가입 결과: " + resultForSignupConfirm);
			
			if (resultForSignupConfirm > 0) {
				nextPage = generateView("signup_ok");
			} else {
				nextPage = generateView("signup_ng");
			}
			
			break;
		
		case "/signin_form.mem":
			
			nextPage = generateView("signin_form");
			
			break;
		
		case "/signin_confirm.mem":
			
			memberService = new MemberService(new MemberDao());
			String signinedMemId = memberService.signinConfirm(request, response);
			
			if (signinedMemId != null) {
				System.out.println("[MemberController] SIGNIN SUCCESS!!");
				
				HttpSession session = request.getSession();
				session.setAttribute("signinedMemId", signinedMemId);
				session.setMaxInactiveInterval(60 * 30);
				
				// 디버깅
				System.out.println("[MemberController] 세션 객체 ID: " + session.getId());
				System.out.println("[MemberController] 회원 ID: "
				        + session.getAttribute("signinedMemId"));
				
				nextPage = generateView("signin_ok");
				
			} else {
				System.out.println("[MemberController] SIGNIN FAIL!!");
				
				nextPage = generateView("signin_ng");
				
			}
			
			break;
			
		case "/signout_confirm.mem":
			
			request.getSession().invalidate();
			//현재 요청된 세션(없으면 생성) 가져옴 -> 세션 무효화 
			nextPage = "/";
			//메인 페이지 경로로 돌아가기
			
			break;
			
		case "/modify.mem":
			
			HttpSession modifySession = request.getSession(false);
			// 기존의 생성된 세션 가져오기.없으면 null 반환

		    if (modifySession == null ||
		    	// 세션 자체가 존재하지 않는지
		        modifySession.getAttribute("signinedMemId") == null) {
		    	// 세션에 로그인 회원 ID가 저장되어 있는지 확인 -> 없으면 로그인 페이지 이동
		        nextPage = generateView("signin_form");
		        break;
		    }

		    String modifyMemId =
		        (String) modifySession.getAttribute("signinedMemId");
		    // 현재 로그인한 회원의 아이디를 세션에서 가져와 변수에 담음(String 형변환)
		    request.setAttribute("signinedMemId", modifyMemId);
		    //request에 signinedMemId라는 이름으로 현재 로그인된 회원 정보 담기

		    memberService = new MemberService(new MemberDao());
		    memberService.selectMemberDto(request, response);

		    nextPage = generateView("modify_form");
		    
			break;


		case "/modify_confirm.mem":

			HttpSession confirmModifySession = request.getSession(false);

			if (confirmModifySession == null ||
				confirmModifySession.getAttribute("signinedMemId") == null) {
				nextPage = generateView("signin_form");
				break;
			}

			String confirmModifyMemId =
					(String) confirmModifySession.getAttribute("signinedMemId");

			request.setAttribute("signinedMemId", confirmModifyMemId);

			memberService = new MemberService(new MemberDao());
			int resultForModify = memberService.modify(request, response);

			if (resultForModify > 0) {

				System.out.println("[MemberController] MODIFY SUCCESS!!");
				nextPage = generateView("modify_result");

			} else {

				System.out.println("[MemberController] MODIFY FAIL!!");
				nextPage = generateView("modify_form");
			}

			break;


		case "/delete_form.mem":

			HttpSession deleteSession = request.getSession(false);

			if (deleteSession == null ||
				deleteSession.getAttribute("signinedMemId") == null) {
				nextPage = generateView("signin_form");
				break;
			}

			String deleteMemId =
					(String) deleteSession.getAttribute("signinedMemId");

			request.setAttribute("signinedMemId", deleteMemId);

			memberService = new MemberService(new MemberDao());
			memberService.deleteMemberDto(request, response);

			nextPage = generateView("delete_form");

			break;


		case "/delete_confirm.mem":

			HttpSession confirmDeleteSession = request.getSession(false);

			if (confirmDeleteSession == null ||
				confirmDeleteSession.getAttribute("signinedMemId") == null) {
				nextPage = generateView("signin_form");
				break;
			}

			String confirmDeleteMemId =
					(String) confirmDeleteSession.getAttribute("signinedMemId");

			request.setAttribute("signinedMemId", confirmDeleteMemId);

			memberService = new MemberService(new MemberDao());
			int resultForDelete = memberService.delete(request, response);

			if (resultForDelete > 0) {

				System.out.println("[MemberController] DELETE SUCCESS!!");
				confirmDeleteSession.invalidate();
				nextPage = "/";

			} else {

				System.out.println("[MemberController] DELETE FAIL!!");
				nextPage = generateView("delete_form");
			}

			break;

			
		}
		
		RequestDispatcher dispatcher = request.getRequestDispatcher(nextPage);
		dispatcher.forward(request, response);
		
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		doGet(request, response);
	}

	private String generateView(String viewName) {
		return "view/member/" + viewName + ".jsp";
		
	}
	
}