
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
                || session.getAttribute("signinedMemberId") == null) {
            return 0;
        }

        String memId =
                (String) session.getAttribute("signinedMemberId");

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

}

