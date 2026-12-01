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
				System.out.println("LOGIN SESSION ID = " + session.getAttribute("signinedMemId"));
				session.setMaxInactiveInterval(60 * 30);
				
				nextPage = generateView("signin_ok");
				
			} else {
				System.out.println("[MemberController] SIGNIN FAIL!!");
				
				nextPage = generateView("signin_ng");
				
			}
			
			break;
			
		case "/signout_confirm.mem":
			
			request.getSession().invalidate();
			nextPage = "/";
			
			break;
			
		case "/modify.mem":
			
			memberService = new MemberService(new MemberDao());
			memberService.selectMemberDto(request, response);
			
			nextPage = generateView("modify_form");
			
			break;
			
		case "/modify_confirm.mem":
			
			memberService = new MemberService(new MemberDao());
			int resultForModify = memberService.modify(request, response);
			
			if (resultForModify > 0 ) {
				System.out.println("[MemberController] MODIFY SUCCESS!!");
				
				nextPage = generateView("modify_result");
				
			} else {
				System.out.println("[MemberController] MODIFY FAIL!!");
				
				nextPage = generateView("modify_form");
			}
			
			break;
			
		case "/delete_form.mem":

		    memberService = new MemberService(new MemberDao());

		    memberService.deleteMemberDto(request, response);

		    nextPage = generateView("delete_form");

		    System.out.println("DELETE PAGE = " + nextPage);
			
			break;
			
		case "/delete_confirm.mem":
			
			 System.out.println("DELETE CONFIRM REQUEST!!");

			    memberService = new MemberService(new MemberDao());

			    int resultForDelete =
			        memberService.delete(request, response);

			    if (resultForDelete > 0) {

			        System.out.println("[MemberController] DELETE SUCCESS!!");

			        request.getSession().invalidate();

			        response.sendRedirect(request.getContextPath() + "/");

			        return;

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