package com.office.ex;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MemberService {

	public int signupConfirm(HttpServletRequest request, HttpServletResponse response) {
		
		String memId = request.getParameter("memId");  		// gildong
		String memPw = request.getParameter("memPw");  		// 1234
		String memMail = request.getParameter("memMail");  	// gildong@gmail.com
		
		MemberDao memberDao = new MemberDao();
		int result = memberDao.insertNewMember(memId, memPw, memMail);
		
		if (result > 0) {
			System.out.println("SIGNUP SUCCESS!!");
			
		} else {
			System.out.println("SIGNUP FAIL!!");
			
		}
		
		return result;
		
	}

	public int signinConfirm(HttpServletRequest request, HttpServletResponse response) {
		
		String memId = request.getParameter("memId");  		// gildong
		String memPw = request.getParameter("memPw");  		// 1234
		
		MemberDao memberDao = new MemberDao();
		String selectedMemId = memberDao.selectMember(memId, memPw);
		
		if (selectedMemId != null) {
			return 1;
			
		} else {
			return 0;
			
		}
	}

}
