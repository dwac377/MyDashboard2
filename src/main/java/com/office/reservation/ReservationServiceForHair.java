
package com.office.reservation;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class ReservationServiceForHair implements iReservationService {

    final private iReservationDao reservationDao;

    public ReservationServiceForHair(iReservationDao reservationDao) {
        this.reservationDao = reservationDao;
    }

    @Override
    public int reservationConfirm(HttpServletRequest request,
            HttpServletResponse response) {

        // JSP에서 전달받은 예약 정보
        String hairSalonName = request.getParameter("hairSalonName");
        String heirType = request.getParameter("heirType");
        String resTime = request.getParameter("resTime");

        // 로그인 세션 확인
        HttpSession session = request.getSession(false);

        if (session == null
                || session.getAttribute("signinedMemId") == null) {
            return 0;
        }

        String memId =
                (String) session.getAttribute("signinedMemId");

        // 입력값 확인
        if (hairSalonName == null || hairSalonName.isBlank()
                || heirType == null || heirType.isBlank()
                || resTime == null || resTime.isBlank()) {
            return 0;
        }

        // 예약 DTO 생성
        ReservationDto reservationDto =
                new ReservationDto(memId, hairSalonName, heirType, resTime);

        // DAO를 통해 예약 정보 등록
        int result = reservationDao.insertNewReservation(reservationDto);

        return result;
    }

    @Override
    public void getMyReservation(HttpServletRequest request,
            HttpServletResponse response) {

        HttpSession session = request.getSession(false);

        if (session == null) {

            request.setAttribute("reservationResult", 0);
            return;

        }

        String memId =
                (String) session.getAttribute("signinedMemId");

        if (memId == null) {

            request.setAttribute("reservationResult", 0);
            return;

        }

        ReservationDto reservationDto =
                reservationDao.selectMyReservation(memId);

        if (reservationDto != null) {

            request.setAttribute("reservationResult", 1);
            request.setAttribute("reservationDto", reservationDto);

        } else {

            request.setAttribute("reservationResult", 0);

        }

    }


	@Override
	public int reservationModifyConfirm(HttpServletRequest request,
	        HttpServletResponse response) {
	
	    HttpSession session = request.getSession(false);
	
	    if (session == null) {
	        return 0;
	    }
	
	    String memId = (String) session.getAttribute("signinedMemId");
	
	    if (memId == null) {
	        return 0;
	    }
	
	    String resNoStr = request.getParameter("resNo");
	    String hairSalonName = request.getParameter("hairSalonName");
	    String heirType = request.getParameter("heirType");
	    String resTime = request.getParameter("resTime");
	
	    if (resNoStr == null || resNoStr.isBlank()
	            || hairSalonName == null || hairSalonName.isBlank()
	            || heirType == null || heirType.isBlank()
	            || resTime == null || resTime.isBlank()) {
	        return 0;
	    }
	
	    try {
	
	        int resNo = Integer.parseInt(resNoStr);
	
	        ReservationDto reservationDto = new ReservationDto(
	                memId, hairSalonName, heirType, resTime);
	
	        reservationDto.setResNo(resNo);
	
	        return reservationDao.updateMyReservation(reservationDto);
	
	    } catch (NumberFormatException e) {
	        e.printStackTrace();
	        return 0;
	    }
	}
	
	
	
	@Override
	public int reservationDeleteConfirm(HttpServletRequest request,
	        HttpServletResponse response) {
	
	    HttpSession session = request.getSession(false);
	
	    if (session == null) {
	        return 0;
	    }
	
	    String memId = (String) session.getAttribute("signinedMemId");
	
	    if (memId == null) {
	        return 0;
	    }
	
	    String resNoStr = request.getParameter("resNo");
	
	    if (resNoStr == null || resNoStr.isBlank()) {
	        return 0;
	    }
	
	    try {
	
	        int resNo = Integer.parseInt(resNoStr);
	
	        return reservationDao.deleteMyReservation(resNo, memId);
	
	    } catch (NumberFormatException e) {
	        e.printStackTrace();
	        return 0;
	    }
	    
	}


}
