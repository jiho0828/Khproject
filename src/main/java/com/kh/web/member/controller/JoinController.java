package com.kh.web.member.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.web.member.model.dto.MemberDto;
import com.kh.web.member.model.service.MemberService;


@WebServlet("/join.do")
public class JoinController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public JoinController() {
        super();
       
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// POST
		// 1. 인코딩설정
		request.setCharacterEncoding("UTF-8");
		
		// 2. request 객체로부터 요청 시 전달 값 Get
		String userId = request.getParameter("userId");
		String userPwd = request.getParameter("userPwd");
		String userName = request.getParameter("userName");
		String email = request.getParameter("email");
		
		// 3. 가공
		MemberDto member = new MemberDto(userId, userPwd, userName, email);
		
		// 4. 요청처리 후 Service단으로 전달
		
		int result = new MemberService().insertMember(member);
		
		// 5. 회원가입 성공 실패 응답화면 다르게
		
		if(result > 0) {
			/*
			request.getRequestDispatcher("/index.jsp")
				   .forward(request, response);
			*/
			response.sendRedirect("/Kh");
		} else {
			request.setAttribute("message", "회원가입실패");
			request.getRequestDispatcher("/WEB-INF/views/common/fail_page.jsp")
				   .forward(request, response);
		}
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
