package com.office.memo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.office.DatabaseInfo;

public class MemoDao implements DatabaseInfo{

	public int insertNewMemo(MemoDto dto) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = -1;
		
		try {
			
			Class.forName(DRIVER);
			
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			String sql = "insert into tbl_memo(memId, memoTitle, memoContent) values(?,?,?)";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, dto.getMemId());
			pstmt.setString(2, dto.getMemoTitle());
			pstmt.setString(3, dto.getMemoContent());
			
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

	public List<MemoDto> selectMemosByMemId(String memId) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		List<MemoDto> dtos = new ArrayList<MemoDto>(); 
		
		try {
			
			Class.forName(DRIVER);
			
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			String sql = "select * from tbl_memo "
	                   + "where memId = ? "
	                   + "order by memoNo desc";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, memId);
			
			rs = pstmt.executeQuery();
			
			while (rs.next()) {
				
				 int memoNo = rs.getInt("memoNo");
		            String memberId = rs.getString("memId");
		            String memoTitle = rs.getString("memoTitle");
		            String memoContent = rs.getString("memoContent");
		            String memoRegDate = rs.getString("memoRegDate");
		            String memoModDate = rs.getString("memoModDate");

		            MemoDto dto = new MemoDto(
		                    memoNo,
		                    memberId,
		                    memoTitle,
		                    memoContent,
		                    memoRegDate,
		                    memoModDate
		            );

		            dtos.add(dto);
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
		
		return dtos;
	}

	public MemoDto selectMemoByMemoNo(int memoNo, String memId) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		List<MemoDto> dtos = new ArrayList<MemoDto>(); 
		
		try {
			
			Class.forName(DRIVER);
			
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			String sql = "select * from tbl_memo "
	                   + "where memId = ? "
	                   + "order by memoNo desc";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, memId);
			
			rs = pstmt.executeQuery();
			
			while (rs.next()) {
				
				 int memoNo = rs.getInt("memoNo");
		            String memberId = rs.getString("memId");
		            String memoTitle = rs.getString("memoTitle");
		            String memoContent = rs.getString("memoContent");
		            String memoRegDate = rs.getString("memoRegDate");
		            String memoModDate = rs.getString("memoModDate");

		            MemoDto dto = new MemoDto(
		                    memoNo,
		                    memberId,
		                    memoTitle,
		                    memoContent,
		                    memoRegDate,
		                    memoModDate
		            );

		            dtos.add(dto);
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
		
		return dtos;
	}
	
	
}
