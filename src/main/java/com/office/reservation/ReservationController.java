package com.office.reservation;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/ReservationController")
public class ReservationController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public ReservationController() { }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String requestURI = request.getRequestURI();
        String contextPath = request.getContextPath();
        String command = requestURI.substring(contextPath.length());
        
        ReservationService reservationService = null;   
        String nextPage = null;
        
        switch (command) {

        case "/todolist_Write_form.lis":

            nextPage = generateView("list_write_form");

            break;
        }
        
        RequestDispatcher dispatcher =
                request.getRequestDispatcher(nextPage);

        dispatcher.forward(request, response);
        
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}
	
	private String generateView(String viewName) {

        return "view/reservation/" + viewName + ".jsp";

    }

}
