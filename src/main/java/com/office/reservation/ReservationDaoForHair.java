
package com.office.reservation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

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

}

