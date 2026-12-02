package com.office.todolist;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.office.DatabaseInfo;

public class TodoListDao implements DatabaseInfo{

	public int insertNewTodoList(TodoListDto todoListDto) {
		int result = 0;
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		
		try {
			
			// 1. 드라이버 로드 in 메모리
			Class.forName(DRIVER);
			
			// 2. 다리건설 Connection 생성 by 인증
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			// 3. SQL 작성 (작업 지시서)
			String sql = "insert into tbl_todolist(listWord, memId) values(?, ?)";
			
			// 4. 일꾼 선택(생성)
			pstmt = conn.prepareStatement(sql);
			
			// 5. 데이터 주입
			pstmt.setString(1, todoListDto.getListWord());
			pstmt.setString(2, todoListDto.getMemId());
			
			// 6. 작업 지시
			result = pstmt.executeUpdate();
			
			/*
			 * executeQuery(): select, Resultset -> while문으로 사용하자
			 * executeUpdate(): insert, update, delete, 반환형(int) -> 영향을 받은 행 수
			 */
			
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			// 8. 외부 자원 해재
			try {
				
				if (pstmt != null) pstmt.close();
				
				if (conn != null) conn.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
				
			}
			
		}
		
		
		
		return result;
	}

	public List<TodoListDto> selectListByMemId(String signinedMemberId) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		List<TodoListDto> todoListDtos = new ArrayList<TodoListDto>();
		
		
		try {
			
			// 1. 드라이버 로드 in 메모리
			Class.forName(DRIVER);
			
			// 2. 다리건설 Connection 생성 by 인증
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			// 3. SQL 작성 (작업 지시서)
			String sql = "SELECT * FROM tbl_todolist "
			           + "WHERE memId = ?";
			
			// 4. 일꾼 선택(생성)
			pstmt = conn.prepareStatement(sql);
			
			// 5. 데이터 주입
			pstmt.setString(1, signinedMemberId);
			
			// 6. 작업 지시
			rs = pstmt.executeQuery();
			
			/*
			 * executeQuery(): select, Resultset -> while문으로 사용하자
			 * executeUpdate(): insert, update, delete, 반환형(int) -> 영향을 받은 행 수
			 */
			
			while(rs.next()) {

			    TodoListDto todoListDto = new TodoListDto();

			    todoListDto.setListNo(rs.getInt("listNo"));
			    todoListDto.setListWord(rs.getString("listWord"));
			    todoListDto.setMemId(rs.getString("memId"));

			    boolean checkBox = rs.getBoolean("checkBox");

			    if (rs.wasNull()) {
			        todoListDto.setCheckBox(null);
			    } else {
			        todoListDto.setCheckBox(checkBox);
			    }

			    todoListDtos.add(todoListDto);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			// 8. 외부 자원 해재
			try {
				
				if (rs != null) rs.close();
				
				if (pstmt != null) pstmt.close();
				
				if (conn != null) conn.close();
				
			} catch (Exception e) {
				e.printStackTrace();
				
			}
			
		}
		
		
		
		return todoListDtos;
	}

	public int updateCheckBox(int listNo, boolean checkBox, String memId) {

	    Connection conn = null;
	    PreparedStatement pstmt = null;

	    int result = 0;

	    try {

	        Class.forName(DRIVER);

	        conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

	        String sql = "UPDATE tbl_todolist "
	                   + "SET checkBox = ? "
	                   + "WHERE listNo = ? "
	                   + "AND memId = ?";

	        pstmt = conn.prepareStatement(sql);

	        pstmt.setBoolean(1, checkBox);
	        pstmt.setInt(2, listNo);
	        pstmt.setString(3, memId);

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

	public TodoListDto selectTodoListByListNo(int listNo, String signinedMemberId) {

		Connection conn = null;
	    PreparedStatement pstmt = null;
	    ResultSet rs = null;

	    TodoListDto todoListDto = null;

	    try {
	        // 1. 드라이버 로드
	        Class.forName(DRIVER);

	        // 2. Connection 생성
	        conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

	        // 3. SQL 작성
	        String sql = "SELECT * FROM tbl_todolist "
	                   + "WHERE listNo = ? "
	                   + "AND memId = ?";

	        // 4. PreparedStatement 생성
	        pstmt = conn.prepareStatement(sql);

	        // 5. 데이터 주입
	        pstmt.setInt(1, listNo);
	        pstmt.setString(2, signinedMemberId);

	        // 6. SQL 실행
	        rs = pstmt.executeQuery();

	        if (rs.next()) {

	            todoListDto = new TodoListDto();

	            todoListDto.setListNo(rs.getInt("listNo"));
	            todoListDto.setListWord(rs.getString("listWord"));
	            todoListDto.setMemId(rs.getString("memId"));

	            boolean checkBox = rs.getBoolean("checkBox");

	            if (rs.wasNull()) {
	                todoListDto.setCheckBox(null);
	            } else {
	                todoListDto.setCheckBox(checkBox);
	            }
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

	    return todoListDto;
		
	}

	public int updateTodoList(TodoListDto todoListDto) {

	    Connection conn = null;
	    PreparedStatement pstmt = null;

	    int result = 0;

	    try {

	        // 1. 드라이버 로드
	        Class.forName(DRIVER);

	        // 2. Connection 생성
	        conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

	        // 3. SQL 작성
	        String sql = "UPDATE tbl_todolist "
	                   + "SET listWord = ? "
	                   + "WHERE listNo = ? "
	                   + "AND memId = ?";

	        // 4. PreparedStatement 생성
	        pstmt = conn.prepareStatement(sql);

	        // 5. 데이터 주입
	        pstmt.setString(1, todoListDto.getListWord());
	        pstmt.setInt(2, todoListDto.getListNo());
	        pstmt.setString(3, todoListDto.getMemId());

	        // 6. SQL 실행
	        result = pstmt.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();

	    } finally {
	        try {

	            // 7. 사용한 자원 해제
	            if (pstmt != null) pstmt.close();
	            if (conn != null) conn.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    return result;
	}

	public int deleteTodoList(int listNo, String signinedMemberId) {

	    Connection conn = null;
	    PreparedStatement pstmt = null;

	    int result = 0;

	    try {

	        // 1. 드라이버 로드
	        Class.forName(DRIVER);

	        // 2. Connection 생성
	        conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

	        // 3. SQL 작성
	        String sql = "DELETE FROM tbl_todolist "
	                   + "WHERE listNo = ? "
	                   + "AND memId = ?";

	        // 4. PreparedStatement 생성
	        pstmt = conn.prepareStatement(sql);

	        // 5. 데이터 주입
	        pstmt.setInt(1, listNo);
	        pstmt.setString(2, signinedMemberId);

	        // 6. SQL 실행
	        result = pstmt.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();

	    } finally {
	        try {

	            // 7. 사용한 자원 해제
	            if (pstmt != null) pstmt.close();
	            if (conn != null) conn.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    return result;
	}
	
}
