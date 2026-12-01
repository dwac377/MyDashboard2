package com.office.member;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.office.DatabaseInfo;

public class MemberDao implements DatabaseInfo {

	public boolean isMember(String memId) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		int result = 0;
		
		try {
			Class.forName(DRIVER);
			
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			String sql =  "select "
						+ 	"count(*) cnt "
						+ "from "
						+ 	"tbl_member "
						+ "where "
						+ 	"memId = ?";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, memId);
			
			rs = pstmt.executeQuery();
			
			while (rs.next()) {
				result = rs.getInt("cnt");
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			try {
				
				if (rs != null) 	rs.close();
				if (pstmt != null) 	pstmt.close();
				if (conn != null) 	conn.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
				
			}
			
		}
		
		return result > 0 ? true : false;
		
	}

	public int insertNewMember(MemberDto memberDto) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = -1;
		
		try {
			
			Class.forName(DRIVER);
			
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			String sql =  "insert into "
						+ "tbl_member(memId, memPw, memMail, memPhone) "
						+ "values(?, ?, ?, ?)";                          
 			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, memberDto.getMemId());
			pstmt.setString(2, memberDto.getMemPw());
			pstmt.setString(3, memberDto.getMemMail());
			pstmt.setString(4, memberDto.getMemPhone());
			
			result = pstmt.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			try {

				if (pstmt != null) 	pstmt.close();
				if (conn != null) 	conn.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
				
			}
			
		}
		
		return result;
		
	}

	public MemberDto selectMemberDtoByMemId(String id) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<MemberDto> memberDtos = new ArrayList<MemberDto>();
		
		try {
			
			Class.forName(DRIVER);
			
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			String sql =  "select "
						+ 	"* "
						+ "from "
						+ 	"tbl_member "
						+ "where "
						+ 	"memId = ?";                          
 			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, id);
			
			rs = pstmt.executeQuery();
			
			while (rs.next()) {
				String memId = rs.getString("memId");
				String memPw = rs.getString("memPw");
				String memMail = rs.getString("memMail");
				String memPhone = rs.getString("memPhone");
//				String memRegDate = rs.getString("memRegDate");
//				String memModDate = rs.getString("memModDate");
				
				MemberDto dto = new MemberDto(memId, memPw, memMail, memPhone);
				
				memberDtos.add(dto);
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			try {

				if (rs != null)		rs.close();
				if (pstmt != null) 	pstmt.close();
				if (conn != null) 	conn.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
				
			}
			
		}
		
		return memberDtos.size() > 0 ? memberDtos.get(0) : null;
		
	}

	public int update(MemberDto memberDto) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = -1;
		
		try {
			
			Class.forName(DRIVER);
			
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			String sql =  "update "
						+ 	"tbl_member "
						+ "set "
						+ 	"memPw 	= ?, "
						+ 	"memMail = ?, "
						+ 	"memPhone = ? "
						+ "where "
						+ 	"memId = ?";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, memberDto.getMemPw());
	        pstmt.setString(2, memberDto.getMemMail());
	        pstmt.setString(3, memberDto.getMemPhone());
	        pstmt.setString(4, memberDto.getMemId());
			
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
	
	public MemberDto selectMember(String memId) {
		
		Connection conn = null;
	    PreparedStatement pstmt = null;
	    ResultSet rs = null;

	    MemberDto memberDto = null;

	    try {

	        Class.forName(DRIVER);

	        conn = DriverManager.getConnection(
	            URL, USERNAME, PASSWORD
	        );

	        String sql =
	            "SELECT memId, memMail, memPhone "
	          + "FROM tbl_member "
	          + "WHERE memId = ?";

	        pstmt = conn.prepareStatement(sql);

	        pstmt.setString(1, memId);

	        rs = pstmt.executeQuery();

	        if (rs.next()) {

	            memberDto = new MemberDto();

	            memberDto.setMemId(rs.getString("memId"));
	            memberDto.setMemMail(rs.getString("memMail"));
	            memberDto.setMemPhone(rs.getString("memPhone"));

	        }

	    } catch (Exception e) {

	        e.printStackTrace();

	    } finally {

	        try {
	            if (rs != null) rs.close();
	            if (pstmt != null) pstmt.close();
	            if (conn != null) conn.close();

	        } catch (Exception e2) {
	            e2.printStackTrace();
	        }
	    }

	    return memberDto;
	}

	public int delete(String memId) {
		
		Connection conn = null;
        PreparedStatement pstmt = null;
        int result = -1;
        
        try {
            
        	Class.forName(DRIVER);
        	
            conn = DriverManager.getConnection(URL, USERNAME, PASSWORD); 
            
            String sql = "delete from "
            			+ 	"tbl_member "
            			+ "WHERE "
            			+ 	"memId = ?";
            
            pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, memId);
            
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