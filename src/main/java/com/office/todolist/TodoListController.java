package com.office.todolist;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("*.lis")
public class TodoListController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public TodoListController() {
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String requestURI = request.getRequestURI();
		String contextPath = request.getContextPath();
		String command = requestURI.substring(contextPath.length());
		
		TodoListService todoListService = null;
		String nextPage = null;
		
		switch (command) {
		case "/Create_todolist_form.lis": {
			
			nextPage = generateView("list_write_form");
			
			break;
		}
		
		}
		
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		doGet(request, response);
	}
	
	private String generateView(String viewName) {
		return "view/todolist/" + viewName + ".jsp";
		
	}

}
