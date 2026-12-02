package com.office.reservation;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface iReservationService {

	int reservationConfirm(HttpServletRequest request, HttpServletResponse response);

}
