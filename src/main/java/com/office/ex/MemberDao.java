package com.office.ex;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MemberDao {

	final private String DRIVER = "com.mysql.cj.jdbc.Driver";
	final private String URL = "jdbc:mysql://192.168.56.101:3306/db_member";
	final private String USERNAME = "root";
	final private String PASSWORD = "1234";
	
	public int insertNewMember(String memId, String memPw, String memMail) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;
		
		try {
			// 1. 드라이버 로딩 in 메모리
			Class.forName(DRIVER);
			
			// 2. Connection
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			// 3. Query문 작성(작업지시서)
			String sql = "insert into tbl_member(memId, memPw, memMail) values(?, ?, ?)";
			
			// 4. PreparedStatement(일꾼)
			pstmt = conn.prepareStatement(sql);
			
			// 5. set data
			pstmt.setString(1, memId);
			pstmt.setString(2, memPw);
			pstmt.setString(3, memMail);
			
			// 6. run(작업지시)
			result = pstmt.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			try {
				
				// 7. 외부 자원 해제
				if (pstmt != null) pstmt.close();
				if (conn != null) conn.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
				
			}
			
		}
		
		return result;
		
	}

	public String selectMember(String memId, String memPw) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<String> ids = new ArrayList<String>();
		
		try {
			// 1. 드라이버 로딩 in 메모리
			Class.forName(DRIVER);
			
			// 2. Connection
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			// 3. Query문 작성(작업지시서)
			String sql = "select * from tbl_member where memId = ? and memPw = ?";
			
			// 4. PreparedStatement(일꾼)
			pstmt = conn.prepareStatement(sql);
			
			// 5. set data
			pstmt.setString(1, memId);
			pstmt.setString(2, memPw);
			
			// 6. run(작업지시)
			rs = pstmt.executeQuery();
			while (rs.next()) {
				
				String id = rs.getString("memId");
				String pw = rs.getString("memPw");
				String mail = rs.getString("memMail");
				
				ids.add(id);
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			try {
				
				// 7. 외부 자원 해제
				if (rs != null) rs.close();
				if (pstmt != null) pstmt.close();
				if (conn != null) conn.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
				
			}
			
		}
		
		return ids.size() > 0 ? ids.get(0) : null;
		
	}

}
