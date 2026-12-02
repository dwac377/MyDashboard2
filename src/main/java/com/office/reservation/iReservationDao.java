package com.office.reservation;


public interface iReservationDao {

    public int insertNewReservation(ReservationDto reservationDto);

    public ReservationDto selectMyReservation(String memId);

    public int updateMyReservation(ReservationDto reservationDto);

    public int deleteMyReservation(int resNo, String memId);

}

