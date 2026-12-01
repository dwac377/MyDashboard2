package com.office.memo;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.office.member.MemberDao;
import com.office.member.MemberService;


@WebServlet("*.memo")
public class MemoController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public MemoController() {
        
       
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {	
		String requestURI = request.getRequestURI();
		String contextPath = request.getContextPath();
		String command = requestURI.substring(contextPath.length());
		
		MemoService memoService = null;
		String nextPage = null;
		
		switch(command) {
		
		case "/memo_write_form.memo" :
			nextPage = generateView("memo_write_form");
			
			break;
			
		case "/memo_write_confirm.memo" :
			
			memoService = new MemoService(new MemoDao());
			
			int result = memoService.insertMemo(request, response);
			
			request.setAttribute("result", result);
			
			nextPage = generateView("memo_write_confirm");
			
			break;
			
			
			
		
		}
		
		RequestDispatcher dispatcher = request.getRequestDispatcher(nextPage);
		dispatcher.forward(request, response);
		
	}
	

	
	private String generateView(String viewName) {
		return "view/memo/" + viewName + ".jsp";
		
	}
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		doGet(request, response);
	}

}
