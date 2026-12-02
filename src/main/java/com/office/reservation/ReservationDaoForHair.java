
package com.office.reservation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.office.DatabaseInfo;

public class ReservationDaoForHair implements iReservationDao , DatabaseInfo{

    @Override
    public int insertNewReservation(ReservationDto reservationDto) {

        Connection conn = null;
        PreparedStatement pstmt = null;

        int result = 0;

        try {
            // JDBC 드라이버 로드
            Class.forName(DRIVER);

            // 데이터베이스 연결
            conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

            // SQL 작성
            String sql = "INSERT INTO tbl_reservation "
                       + "(memId, hairSalonName, heirType, resTime) "
                       + "VALUES (?, ?, ?, ?)";

            pstmt = conn.prepareStatement(sql);

            // DTO 데이터 설정
            pstmt.setString(1, reservationDto.getMemId());
            pstmt.setString(2, reservationDto.getHairSalonName());
            pstmt.setString(3, reservationDto.getHeirType());
            pstmt.setString(4, reservationDto.getResTime());

            // SQL 실행
            result = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();

        } finally {

            try {
                if (pstmt != null) {
                    pstmt.close();
                }

                if (conn != null) {
                    conn.close();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return result;
    }

    @Override
    public ReservationDto selectMyReservation(String memId) {

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        ReservationDto reservationDto = null;

        try {
            Class.forName(DRIVER);

            conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

            String sql = "SELECT * FROM tbl_reservation "
                       + "WHERE memId = ? "
                       + "ORDER BY resNo DESC "
                       + "LIMIT 1";

            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, memId);

            rs = pstmt.executeQuery();

            if (rs.next()) {

                reservationDto = new ReservationDto();

                reservationDto.setResNo(rs.getInt("resNo"));
                reservationDto.setMemId(rs.getString("memId"));
                reservationDto.setHairSalonName(rs.getString("hairSalonName"));
                reservationDto.setHeirType(rs.getString("heirType"));
                reservationDto.setResTime(rs.getString("resTime"));

            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {

            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return reservationDto;
    }


	@Override
	public int updateMyReservation(ReservationDto reservationDto) {
	
	    Connection conn = null;
	    PreparedStatement pstmt = null;
	
	    int result = 0;
	
	    try {
	
	        conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
	
	        String sql = "UPDATE tbl_reservation SET "
	                   + "hairSalonName = ?, "
	                   + "heirType = ?, "
	                   + "resTime = ? "
	                   + "WHERE resNo = ? AND memId = ?";
	
	        pstmt = conn.prepareStatement(sql);
	
	        pstmt.setString(1, reservationDto.getHairSalonName());
	        pstmt.setString(2, reservationDto.getHeirType());
	        pstmt.setString(3, reservationDto.getResTime());
	        pstmt.setInt(4, reservationDto.getResNo());
	        pstmt.setString(5, reservationDto.getMemId());
	
	        result = pstmt.executeUpdate();
	
	    } catch (Exception e) {
	        e.printStackTrace();
	
	    } finally {
	
	        try {
	            if (pstmt != null) pstmt.close();
	            if (conn != null) conn.close();
	
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	
	    return result;
	}
	
	
	
	@Override
	public int deleteMyReservation(int resNo, String memId) {
	
	    Connection conn = null;
	    PreparedStatement pstmt = null;
	
	    int result = 0;
	
	    try {
	
	        conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
	
	        String sql = "DELETE FROM tbl_reservation "
	                   + "WHERE resNo = ? AND memId = ?";
	
	        pstmt = conn.prepareStatement(sql);
	
	        pstmt.setInt(1, resNo);
	        pstmt.setString(2, memId);
	
	        result = pstmt.executeUpdate();
	
	    } catch (Exception e) {
	        e.printStackTrace();
	
	    } finally {
	
	        try {
	            if (pstmt != null) pstmt.close();
	            if (conn != null) conn.close();
	
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	
	    return result;
	}


}

