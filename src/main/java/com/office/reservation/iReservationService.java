package com.office.reservation;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public interface iReservationService {

    public int reservationConfirm(HttpServletRequest request,
            HttpServletResponse response);

    public void getMyReservation(HttpServletRequest request,
            HttpServletResponse response);

    public int reservationModifyConfirm(HttpServletRequest request,
            HttpServletResponse response);

    public int reservationDeleteConfirm(HttpServletRequest request,
            HttpServletResponse response);

}

