package com.office.reservation;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("*.res")
public class ReservationController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public ReservationController() { }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String requestURI = request.getRequestURI();
        String contextPath = request.getContextPath();
        String command = requestURI.substring(contextPath.length());
        
        iReservationService reservationService = null;   
        String nextPage = null;
        
        switch (command) {

        case "/hairsalon_reservation_form.res":

            nextPage = generateView("reservation_form");

            break;
            

		case "/hairsalon_reservation_confirm.res":
		
		    reservationService =
		        new ReservationServiceForHair(new ReservationDaoForHair());
		
		    int resultForReservation =
		        reservationService.reservationConfirm(request, response);
		
		    request.setAttribute("reservationResult", resultForReservation);
		
		    request.setAttribute("hairSalonName", request.getParameter("hairSalonName"));
		    request.setAttribute("heirType", request.getParameter("heirType"));
		    request.setAttribute("resTime", request.getParameter("resTime"));
		
		    nextPage = generateView("reservation_view");
		
		    break;
		
		
		case "/hairsalon_reservation_view.res":
		
		    reservationService =
		        new ReservationServiceForHair(new ReservationDaoForHair());
		
		    reservationService.getMyReservation(request, response);
		
		    nextPage = generateView("reservation_view");
		
		    break;
		
		
		// 예약 수정 화면
		case "/hairsalon_reservation_modify_form.res":
		
		    reservationService =
		        new ReservationServiceForHair(new ReservationDaoForHair());
		
		    reservationService.getMyReservation(request, response);
		
		    nextPage = generateView("reservation_modify_form");
		
		    break;
		
		
		// 예약 수정 처리
		case "/hairsalon_reservation_modify_confirm.res":
		
		    reservationService =
		        new ReservationServiceForHair(new ReservationDaoForHair());
		
		    int resultForModify =
		        reservationService.reservationModifyConfirm(request, response);
		
		    request.setAttribute("modifyResult", resultForModify);
		
		    reservationService.getMyReservation(request, response);
		
		    nextPage = generateView("reservation_view");
		
		    break;
		
		
		// 예약 취소 처리
		case "/hairsalon_reservation_delete_confirm.res":

		    reservationService =
		        new ReservationServiceForHair(new ReservationDaoForHair());

		    int resultForDelete =
		        reservationService.reservationDeleteConfirm(request, response);

		    if (resultForDelete > 0) {

		        // 예약 취소 성공
		        nextPage = generateView("reservation_form");

		    } else {

		        // 예약 취소 실패
		        reservationService.getMyReservation(request, response);
		        request.setAttribute("deleteResult", 0);

		        nextPage = generateView("reservation_view");

		    }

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

