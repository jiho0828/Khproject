<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>kh501</title>
</head>
<body>
	<!-- 
		WEB환경에서의 CRUD
		
		실습 겸 숙제 -> 나만의 회원 서비스 만들기
		05/11 공지사항 목록 조회 구현, 화면 테이블 페이징처리
		
		실습 -> 회원가입 흐름 
		
		* 회원서비스
		로그인/로그아웃, 회원가입, 내정보조회, 내정보변경, 비밀번호변경, 회원탈퇴
		
		* 일반게시판서비스
		게시글목록조회(페이징처리), 상세조회, 게시글작성(첨부파일 1개 업로드), 게시글 수정, 게시글 삭제
		댓글서비스, 게시글검색
		
		* 사전게시판서비스
		사전게시글목록조회(썸넬), 상세조회, 게시글작성(다중파일업로드)
	 -->
	 
	 <jsp:include page="WEB-INF/views/include/header.jsp"/>
	 <jsp:include page="WEB-INF/views/include/main.jsp"/>
	 <jsp:include page="WEB-INF/views/include/footer.jsp"/>
	 
</body>
</html>