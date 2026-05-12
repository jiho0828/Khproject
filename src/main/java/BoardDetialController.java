

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.web.member.model.service.BoardService;




@WebServlet("/detail.bo")
public class BoardDetialController extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public BoardDetialController() {
        super();
        
    }

	
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
        Long boardNo = Long.parseLong(request.getParameter("boardNo"));
    		
        BoardResponse board = new BoardService().selectBoard(boardNo);
    		
        if(board != null) {
            request.setAttribute("board", board.getBoard());
            request.setAttribute("attachment", board.getAttachment());

            request.getRequestDispatcher("/WEB-INF/views/board/detail.jsp")
                   .forward(request, response);
    		
        } else {
            request.getSession().setAttribute("message", "게시글조회실패");
            response.sendRedirect("/Kh/fail.do");
        }
    }
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
