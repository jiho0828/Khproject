package com.kh.web.member.model.service;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import com.kh.web.common.Template;
import com.kh.web.common.model.dto.PageInfo;
import com.kh.web.member.model.dao.BoardDao;
import com.kh.web.member.model.dto.AttachmentDto;
import com.kh.web.member.model.dto.BoardDto;

public class BoardService {

	private BoardDao bd = new BoardDao();

	public int selectBoardCount() {

		SqlSession sqlSession = Template.getSqlSession();

		int result = bd.selectBoardCount(sqlSession);

		sqlSession.close();

		return result;
	}
	
	public List<BoardDto> selectBoardList(PageInfo pi){
		
		SqlSession sqlSession = Template.getSqlSession();
		
		List<BoardDto> boards = bd.selectBoardList(sqlSession, pi);
		
		sqlSession.close();
		
		return boards;
		
	}
	
	public int insertBoard(BoardDto board, AttachmentDto at) {
		
		SqlSession sqlSession = Template.getSqlSession();
		
		String newTitle = board.getBoardTitle().replaceAll("<", "&lt;");
		board.setBoardTitle(newTitle);
		
		int result = bd.insertBoard(sqlSession,  board);
		int atResult = 1;
		
		if(at !=null) {
			at.setRefBno(board.getBoardNo());
			atResult = bd.insertAttachment(sqlSession, at);
		}
		if(result* atResult > 0) {
			sqlSession.commit();
		} else {
			sqlSession.rollback();
			
		}
		
		sqlSession.close();
		
		return (result * atResult);
		
		
		
	}
	
	public BoardDto selectBoard(Long boardNo) {
		
		SqlSession sqlSession = Template.getSqlSession();
		
		// 총 DB에 세번 가야 함 
		// UPDATE -> 조회수를 증가시키고 -> COMMIT
		// SELECT -> BOARD
		// SELECT -> ATTACHMENT
		
		int result = bd.increaseCount(sqlSession, boardNo);
		BoardResponse br = null;
		if(result > 0) {
			sqlSession.commit();
			BoardDto board = bd.selectBoard(sqlSession, boardNo);
			AttachmentDto attachment = bd.selectAttachment(sqlSession, boardNo);
			br = new BoardResponse();
			br.setBoard(board);
			br.setAttachment(attachment);
			sqlSession.close();
			return br;
			
		}
		sqlSession.close();
		return br;
	}
	
	public int deleteBoard(BoardDto board) {
		SqlSession sqlSession = Template.getSqlSession();
		
		BoardDto boardResult = bd.selectBoard(sqlSession, board.getBoardNo());
		
		if(boardResult.getUserNo().longValue() != board.getUserNo()) {
			return 0;
		}
		
		int result = bd.deleteBoard(sqlSession, board);
		
		AttachmentDto attachment = bd.selectAttachment(sqlSession, board.getBoardNo());
		
		if(attachment !=null) {
			result *= bd.deleteAttachment(sqlSession, board.getBoardNo());
		}
		
		if(result > 0) {
			sqlSession.commit();
		} else {
			sqlSession.rollback();
		}
		
		return result;
		
	
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}