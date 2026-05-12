package com.kh.web.member.controller;

import java.io.IOException;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.web.member.model.dto.MemberDto;
import com.kh.web.member.model.service.MemberService;


@WebServlet("/update.me")
public class UpdatememberController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public UpdatememberController() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		//request.setCharacterEncoding("UTF-8");
	
	String userName = request.getParameter("uesrName");
	String email = request.getParameter("email");
	
	HttpSession session = request.getSession();
	MemberDto member = (MemberDto)session.getAttribute("uesrInfo");
	Long uesrNo = member.getUserNo();
	
	Long no = ((MemberDto)request.getSession().getAttribute("userInfo")).getUserNo();
	/*
	Map<String, String> map = new HashMap();
	map.put("userName", userName);
	map.put("email", email);
	map.put("user, String.valueOf(uesrNo"));
	*/
	
	Map<String, String> map = Map.of("userName", userName
											   ,"email", email
											   ,"uesrNo", String.valueOf(uesrNo));
	
	int userInfo = new MemberService().updateMember(map);
	
	//if(userInfo != null) {
		
		session.setAttribute("userInfo", userInfo);
	
	//int result = new MemberService().updateMember(map);
	
	
	//if(result > 0) {
		//member.setEmail(email);
		//member.setUserName(userName);
		
		//request.getRequestDispatcher("WEB-INF/views/member/my_page.jsp").forward(request, response);
		
		response.sendRedirect("/Kh/mypage.do");
	
	//} else {
		request.setAttribute("message", "정보 수집 실패");
		request.getRequestDispatcher("/WEB-INF/views/common/fail_page.jsp").forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
