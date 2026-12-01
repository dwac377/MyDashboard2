package com.office.memo;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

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
		String memId;
		HttpSession session;
		
		switch(command) {
		
		case "/memo_home.memo" :
			
			nextPage = generateView("memo_home");
			
			break;
		
		case "/memo_write_form.memo" :
			nextPage = generateView("memo_write_form");
			
			break;
			
		case "/memo_write_confirm.memo" :
			
			memoService = new MemoService(new MemoDao());
			
			int memoWriteresult = memoService.insertMemo(request, response);

			request.setAttribute("result", memoWriteresult);
			
			nextPage = generateView("memo_write_confirm");
			
			break;
			
		case "/memo_list.memo" :
			
			memoService = new MemoService(new MemoDao());
			
			session = request.getSession();
			memId = (String) session.getAttribute("signinedMemId");
			
			List<MemoDto> memoDtos = memoService.getMemoList(memId);
			
			request.setAttribute("memoDtos", memoDtos);
			
			nextPage = generateView("memo_list");
			
			break;	
			
		case "/memo_detail.memo":

            int memoNo = Integer.parseInt(request.getParameter("memoNo"));
            
            session = request.getSession();
            memId = (String) session.getAttribute("signinedMemId");

            MemoDto memoDto = memoService.getMemoDetail(memoNo, memId);

            request.setAttribute("memoDto", memoDto);

            nextPage = generateView("memo_detail");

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
