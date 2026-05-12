package com.kh.web.member.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/logout.do")
public class LogoutController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public LogoutController() {
        super();
       
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 로그인 -> 인증에 성공한 사용자의 정보를 서버축 저장소인 세션에 저장
		// 로그아웃 -> 세션에 저장되어있는 인증된 사용자의 정보를 제거
		HttpSession session = request.getSession();
		session.removeAttribute("uesrInfo");
		session.setAttribute("arletMsg", "추키");
		response.sendRedirect("/Kh");
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
