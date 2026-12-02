package com.office.reservation;

public class ReservationService {
	
	final private ReservationDao reservationDao;
	
	public ReservationService(ReservationDao reservationDao) {
		this.reservationDao = reservationDao;
		
	}
	
}
