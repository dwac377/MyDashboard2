package com.office.diary;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.office.DatabaseInfo;

public class DiaryDao implements DatabaseInfo {
	
	public int insertNewDiary(DiaryDto diaryDto) {
		
		int result = 0;
		Connection conn = null;
		PreparedStatement pstmt = null;
		
		try {
			Class.forName(DRIVER);
			
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			String sql = "insert into "
					+ "tbl_diary(diaryWord, memId) "
					+ "values(?, ?)";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, diaryDto.getDiaryWord());
			pstmt.setString(2, diaryDto.getMemId());
			
			result = pstmt.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			try {
				if(pstmt != null) pstmt.close();
				if(conn != null) conn.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
				
			}

		}

		return result;
		
	}

	public List<DiaryDto> selectDiariesByMemId(String signInedMemberId) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<DiaryDto> diaryDtos = new ArrayList<DiaryDto>();
		
		try {
			Class.forName(DRIVER);
		
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			String sql =  "select * from "
						+ "tbl_diary td "
						+ "join tbl_member tm "
						+ "on td.memId = tm.memId "
						+ "where td.memId = ?";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, signInedMemberId);
			
			rs = pstmt.executeQuery();
			
			while (rs.next()) {
				int diaryNo = rs.getInt("diaryNo");
				String diaryWord = rs.getString("diaryWord");
				String memId = rs.getString("memId");
				String diaryRegDate = rs.getString("diaryRegDate");
				String diaryModDate = rs.getString("diaryModDate");
				String memPw = rs.getString("memPw");
				String memMail = rs.getString("memMail");
				String memPhone = rs.getString("memPhone");
				
				DiaryDto diaryDto = new DiaryDto();
				
				diaryDto.setDiaryNo(diaryNo);
				diaryDto.setDiaryWord(diaryWord);
				diaryDto.setDiaryRegDate(diaryRegDate);
				diaryDto.setDiaryModDate(diaryModDate);
				
				diaryDto.setMemId(memId);
				diaryDto.setMemPw(memPw);
				diaryDto.setMemMail(memMail);
				diaryDto.setMemPhone(memPhone);
				
				diaryDtos.add(diaryDto);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			try {
				if(rs != null) rs.close();
				if(pstmt != null) pstmt.close();
				if(conn != null) conn.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
				
			}

		}

		return diaryDtos;
		
	}
	
	public int deleteDiary(int diaryNo, String signInedMemberId) {

	    Connection conn = null;
	    PreparedStatement pstmt = null;

	    int result = 0;

	    try {
	        Class.forName(DRIVER);

	        conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

	        String sql = "DELETE FROM tbl_diary "
	                   + "WHERE diaryNo = ? "
	                   + "AND memId = ?";

	        pstmt = conn.prepareStatement(sql);

	        pstmt.setInt(1, diaryNo);
	        pstmt.setString(2, signInedMemberId);

	        result = pstmt.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();

	    } finally {

	        try {
	            if (pstmt != null) pstmt.close();
	            if (conn != null) conn.close();

	        } catch (Exception e2) {
	            e2.printStackTrace();
	        }
	    }

	    return result;
	}

}