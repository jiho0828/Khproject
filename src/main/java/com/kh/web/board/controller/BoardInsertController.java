package com.kh.web.board.controller;

import java.io.File;
import java.io.IOException;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.fileupload.servlet.ServletFileUpload;

import com.kh.web.member.model.dto.BoardDto;
import com.kh.web.common.MyRenamePolicy;
import com.kh.web.member.model.dto.AttachmentDto;
import com.kh.web.member.model.dto.MemberDto;
import com.kh.web.member.model.service.BoardService;
import com.oreilly.servlet.MultipartRequest;


@WebServlet("/insert.bo")
public class BoardInsertController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public BoardInsertController() {
        super();
       
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	//	String boardTitle = request.getParameter("boardTitle");
	//	System.out.println(boardTitle);
		
		// form태그로 요청했을 때 multpart/form-data형식으로 요청한다면
		// request.getparameter로는 요청 시 전달값을 뽑아낼 수 없삼

		HttpSession session = request.getSession();
		MemberDto member = (MemberDto)session.getAttribute("uesrInfo");
		if(member == null) {
			session.setAttribute("message", "글쓰기는 로그인 이후 가능");
			response.sendRedirect("/Kh/fail.do");
			return;
		}
		
		// 테이블에 컬럼(ROLE) 만들기 ADMIN/USER
		
		// 요청이 multipart방식으로 잘 왔는가 확인
		if(ServletFileUpload.isMultipartContent(request)) {
			
			// System.out.println("요청");
		
			// 2) 파일 전송 시 필요한 세팅
			// 2_1) 파일 용량 제한
			
			/*
			 * 1bit -> 한 칸
			 * 
			 * bit X 8 -> 1Byte -> KByte -> MByte -> GByte -> TByte
			 */
			
			int maxSize = 10 * 1024 * 1024;
			
			//2_2 서버의 파일을 저장할 경로를 얻어야 함
			// PageContext
			// HttpServletRequest 
			// HttpSession
			// ServletContext -> getRealPath()
			//request.getServletContext()
			ServletContext application = session.getServletContext();
			String savePath = application.getRealPath("/resources/board_upfiles");
			// System.out.println(savePath);
			// 장점
			// 동적으로 실제 경로 확인 | 서버환경에 관계 없이 동작
			// 단점
			// WAR파일 배포 시 파일이 사라짐
			
			// 3. 파일 업로드 
			
			// a.jpg 	a2.jpg	 a3.jpg
			// 
			/*
			 * HttpServletRequest 
			 * 
			 * ->
			 * 
			 * MultiparRequest 객체로 변환
			 * 
			 * MultipartRequest multiRequest = 
			 * new MultiRequest(request, 저장경로 용량제한 인코딩방식 파일명을 수정해주는 rename메소드를 가지고 있는 객체)
			 * 
			 * 생성자를 호출하면 자동으로 파일이 업로드
			 * 
			 * 일반적으로 파일의 경우 반드시 파일명을 변경해서 업로드하는것이 관례
			 * 
			 * 똑같은 파일며응ㄹ 방지하기 위해서 / 파일명에 한글 특수문자 공백문자 포함될 경우 서버에따라 문제가 발생
			 * 
			 */
			MultipartRequest multiRequest = 
					new MultipartRequest(request, savePath, maxSize, "UTF-8", new MyRenamePolicy());
			// 파일 업로드 확인
			
			String boardTitle = multiRequest.getParameter("boardTitle");
			
			String boardContent = multiRequest.getParameter("boardContent");
			Long userNo = member.getUserNo();
			
			BoardDto board = new BoardDto();
			board.setBoardTitle(boardTitle);
			board.setBoardContent(boardContent);
			
			AttachmentDto at = null;
			//System.out.println(multiRequest.getOriginalFileName("upfile"));
			
			if(multiRequest.getOriginalFileName("upfile") != null) {
				
				// 첨부파일 존재
				at = new AttachmentDto();
				
				// originName
				at.setOriginName(multiRequest.getOriginalFileName("upfile"));
				// changeName
				at.setOriginName(multiRequest.getFilesystemName("upfile"));
				// filePath
				at.setFilePath("resources/board_upfiles");
				// BoardType
				at.setBoardType("C");
				// FileLevel
				at.setFileLevel(2);
			}
			int result = new BoardService().insertBoard(board, at);
			if(result > 0) {
			/*	
				int listCount;
				int currentPage;
				request.getRequestDispatcher("/WEB_INF/views/board/boards.jsp")
				.forward(request, response);
			*/
				response.sendRedirect("/Kh/boards.do?page=1");
			} else {
				
				if(at !=null) {
					new File(savePath + "/" + at.getChangeName()).delete();
				}
				
				session.setAttribute("message", "작성 실패");
				response.sendRedirect("/Kh/fail.do");
				
			}
			
		}
		
	}


	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
