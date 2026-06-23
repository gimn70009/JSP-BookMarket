package mvc.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;


import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import mvc.model.BoardDAO;
import mvc.model.BoardDTO;

public class BoardController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	static final int LISTCOUNT = 10; 

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String RequestURI = request.getRequestURI();
		String contextPath = request.getContextPath();
		String command = RequestURI.substring(contextPath.length());
		
		response.setContentType("text/html; charset=utf-8");
		request.setCharacterEncoding("utf-8");
	
		if (command.equals("/BoardListAction.do")) {//등록된 글 목록 페이지 출력하기
			requestBoardList(request);
			RequestDispatcher rd = request.getRequestDispatcher("./board/list.jsp");
			rd.forward(request, response);
		} else if (command.equals("/BoardWriteForm.do")) { //글 등록 페이지 출력
				requestLoginName(request);
				RequestDispatcher rd = request.getRequestDispatcher("./board/writeForm.jsp");
				rd.forward(request, response);				
		} else if (command.equals("/BoardWriteAction.do")) {//새로운 글 등록
				requestBoardWrite(request);
				response.sendRedirect(request.getContextPath() + "/BoardListAction.do?pageNum=1");
				return;						
		} else if (command.equals("/BoardViewAction.do")) {//선택된 글 상자 페이지 가져오기
				requestBoardView(request);
				RequestDispatcher rd = request.getRequestDispatcher("/BoardView.do");
				rd.forward(request, response);						
		} else if (command.equals("/BoardView.do")) {  //글 상세 페이지 출
				RequestDispatcher rd = request.getRequestDispatcher("./board/view.jsp");
				rd.forward(request, response);	
		} else if (command.equals("/BoardUpdateAction.do")) { //선택된 글 수정하기
				int result = requestBoardUpdate(request);
				if (result == 0) {
			        PrintWriter out = response.getWriter();
			        out.println("<script>");
			        out.println("alert('작성자 또는 비밀번호가 일치하지 않아 수정할 수 없습니다.');");
			        out.println("history.back();");
			        out.println("</script>");
			        return;
			    }
				response.sendRedirect(request.getContextPath() + "/BoardListAction.do?pageNum=1");
				return;
		}else if (command.equals("/BoardDeleteAction.do")) { //선택된 글 삭제하기
				int result = requestBoardDelete(request);
				if (result == 0) {
			        PrintWriter out = response.getWriter();
			        out.println("<script>");
			        out.println("alert('작성자 또는 비밀번호가 일치하지 않아 삭제할 수 없습니다.');");
			        out.println("history.back();");
			        out.println("</script>");
			        return;
			    }
				response.sendRedirect(request.getContextPath() + "/BoardListAction.do?pageNum=1");
				return;			
		}else if (command.equals("/BoardReplyAction.do")) { // 댓글 등록하기
		    requestBoardReply(request);

		    String pageNum = request.getParameter("pageNum");
		    if (pageNum == null) {
		        pageNum = "1";
		    }

		    response.sendRedirect(request.getContextPath() + "/BoardListAction.do?pageNum=" + pageNum);
		    return;
		}else if (command.equals("/BoardReplyForm.do")) {
			requestBoardView(request);

			RequestDispatcher rd = request.getRequestDispatcher("./board/replyForm.jsp");
			rd.forward(request, response);
		}else if (command.equals("/AdminBoardListAction.do")) { // 관리자 게시판 보기 기능

		    String sessionId = (String) request.getSession().getAttribute("sessionId");

		    if (sessionId == null || !sessionId.equals("admin1")) {
		        response.sendRedirect(request.getContextPath() + "/member/loginMember.jsp");
		        return;
		    }

		    requestBoardList(request);

		    RequestDispatcher rd = request.getRequestDispatcher("./board/adminList.jsp");
		    rd.forward(request, response);
		}else if (command.equals("/AdminBoardDeleteAction.do")) { // 관리자 게시판 댓글, 글 삭제기능

		    String sessionId = (String) request.getSession().getAttribute("sessionId");

		    if (sessionId == null || !sessionId.equals("admin1")) {
		        response.sendRedirect(request.getContextPath() + "/member/loginMember.jsp");
		        return;
		    }

		    int num = Integer.parseInt(request.getParameter("num"));

		    String pageNum = request.getParameter("pageNum");
		    if (pageNum == null) {
		        pageNum = "1";
		    }

		    BoardDAO dao = BoardDAO.getInstance();
		    dao.adminDeleteBoard(num);

		    response.sendRedirect(request.getContextPath() + "/AdminBoardListAction.do?pageNum=" + pageNum);
		    return;
		}else if (command.equals("/AdminBoardUpdateForm.do")) { // 관리자 게시판 댓글, 글 수정 화면

		    String sessionId = (String) request.getSession().getAttribute("sessionId");

		    if (sessionId == null || !sessionId.equals("admin1")) {
		        response.sendRedirect(request.getContextPath() + "/member/loginMember.jsp");
		        return;
		    }

		    requestBoardView(request);

		    RequestDispatcher rd = request.getRequestDispatcher("./board/adminUpdateForm.jsp");
		    rd.forward(request, response);
		}else if (command.equals("/AdminBoardUpdateAction.do")) { // 관리자 게시판 댓글, 글 수정 기능

		    String sessionId = (String) request.getSession().getAttribute("sessionId");

		    if (sessionId == null || !sessionId.equals("admin1")) {
		        response.sendRedirect(request.getContextPath() + "/member/loginMember.jsp");
		        return;
		    }

		    int result = requestAdminBoardUpdate(request);

		    String pageNum = request.getParameter("pageNum");
		    if (pageNum == null) {
		        pageNum = "1";
		    }

		    if (result == 0) {
		        PrintWriter out = response.getWriter();
		        out.println("<script>");
		        out.println("alert('수정에 실패했습니다.');");
		        out.println("history.back();");
		        out.println("</script>");
		        return;
		    }

		    response.sendRedirect(request.getContextPath() + "/AdminBoardListAction.do?pageNum=" + pageNum);
		    return;
		}
	}
	//등록된 글 목록 가져오기
	public void requestBoardList(HttpServletRequest request){
			
		BoardDAO dao = BoardDAO.getInstance();
		ArrayList<BoardDTO> boardlist = new ArrayList<BoardDTO>();
		
	  	int pageNum=1;
		int limit=LISTCOUNT;
		
		if(request.getParameter("pageNum")!=null)
			pageNum=Integer.parseInt(request.getParameter("pageNum"));
				
		String items = request.getParameter("items");
		String text = request.getParameter("text");
		
		int total_record=dao.getListCount(items, text);
		boardlist = dao.getBoardList(pageNum,limit, items, text); 
		
		
		int total_page;
		
		if (total_record % limit == 0){     
	     	total_page =total_record/limit;
	     	Math.floor(total_page);  
		}
		else{
		   total_page =total_record/limit;
		   Math.floor(total_page); 
		   total_page =  total_page + 1; 
		}		
   
   		request.setAttribute("pageNum", pageNum);		  
   		request.setAttribute("total_page", total_page);   
		request.setAttribute("total_record",total_record); 
		request.setAttribute("boardlist", boardlist);								
	}
	//인증된 사용자명 가져오기
	public void requestLoginName(HttpServletRequest request){
					
		String id = request.getParameter("id");
		
		BoardDAO  dao = BoardDAO.getInstance();
		
		String name = dao.getLoginNameById(id);		
		
		request.setAttribute("name", name);									
	}
   //새로운 글 등록하기
	public void requestBoardWrite(HttpServletRequest request){
					
		BoardDAO dao = BoardDAO.getInstance();		
		
		BoardDTO board = new BoardDTO();
		board.setId(request.getParameter("id"));
		board.setName(request.getParameter("name"));
		board.setSubject(request.getParameter("subject"));
		board.setContent(request.getParameter("content"));
		board.setPasswd(request.getParameter("passwd"));
		board.setParentNum(0);
		
		System.out.println(request.getParameter("name"));
		System.out.println(request.getParameter("subject"));
		System.out.println(request.getParameter("content"));
		java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("yyyy/MM/dd(HH:mm:ss)");
		String regist_day = formatter.format(new java.util.Date()); 
		
		board.setHit(0);
		board.setRegist_day(regist_day);
		board.setIp(request.getRemoteAddr());			
		
		dao.insertBoard(board);								
	}
	//선택된 글 상세 페이지 가져오기
	public void requestBoardView(HttpServletRequest request){
					
		BoardDAO dao = BoardDAO.getInstance();
		int num = Integer.parseInt(request.getParameter("num"));
		int pageNum = Integer.parseInt(request.getParameter("pageNum"));	
		
		BoardDTO board = new BoardDTO();
		board = dao.getBoardByNum(num, pageNum);		
		
		request.setAttribute("num", num);		 
   		request.setAttribute("page", pageNum); 
   		request.setAttribute("board", board);   									
	}
	
	//선택된 글 내용 수정하기
	public int requestBoardUpdate(HttpServletRequest request) {

	    int num = Integer.parseInt(request.getParameter("num"));

	    BoardDAO dao = BoardDAO.getInstance();

	    String sessionId = (String) request.getSession().getAttribute("sessionId");

	    if (sessionId == null) {
	        return 0;
	    }

	    String loginName = dao.getLoginNameById(sessionId);

	    if (loginName == null) {
	        loginName = sessionId;
	    } else {
	        loginName = loginName.trim();
	    }

	    BoardDTO board = new BoardDTO();

	    board.setNum(num);
	    board.setId(sessionId);
	    board.setName(loginName);

	    String content = request.getParameter("content").trim();

	    String parentNumStr = request.getParameter("parent_num");
	    int parentNum = 0;

	    if (parentNumStr != null) {
	        parentNum = Integer.parseInt(parentNumStr);
	    }

	    String subject;

	    if (parentNum != 0) {
	        // 댓글이면 제목 칸이 없으므로 댓글 내용을 제목으로도 저장
	        subject = content;
	        if (subject.length() > 100) {
	            subject = subject.substring(0, 100);
	        }
	    } else {
	        // 원글이면 제목 input에서 가져옴
	        subject = request.getParameter("subject").trim();
	    }

	    board.setSubject(subject);
	    board.setContent(content);
	    board.setPasswd(request.getParameter("passwd").trim());

	    return dao.updateBoard(board);
	}
	
	//선택된 글 삭제하기
	public int requestBoardDelete(HttpServletRequest request) {

	    int num = Integer.parseInt(request.getParameter("num"));

	    BoardDAO dao = BoardDAO.getInstance();

	    String sessionId = (String) request.getSession().getAttribute("sessionId");

	    if (sessionId == null) {
	        return 0;
	    }

	    String loginName = dao.getLoginNameById(sessionId);
	    String passwd = request.getParameter("passwd");

	    return dao.deleteBoard(num, sessionId, loginName, passwd);
	}
	
	// 댓글 등록하기
	public void requestBoardReply(HttpServletRequest request) {

	    BoardDAO dao = BoardDAO.getInstance();

	    String sessionId = (String) request.getSession().getAttribute("sessionId");

	    if (sessionId == null) {
	        return;
	    }

	    String loginName = dao.getLoginNameById(sessionId);

	    BoardDTO board = new BoardDTO();

	    int parentNum = Integer.parseInt(request.getParameter("parent_num"));

	    board.setId(sessionId);
	    board.setName(loginName);
	    String content = request.getParameter("content").trim();

	    String subject = content;
	    if (subject.length() > 100) {
	        subject = subject.substring(0, 100);
	    }

	    board.setSubject(subject);
	    board.setContent(content);
	    board.setPasswd(request.getParameter("passwd"));
	    board.setParentNum(parentNum);

	    java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("yyyy/MM/dd(HH:mm:ss)");
	    String regist_day = formatter.format(new java.util.Date());

	    board.setHit(0);
	    board.setRegist_day(regist_day);
	    board.setIp(request.getRemoteAddr());

	    dao.insertBoard(board);
	}
	
	// 관리자가 선택한 글 수정하기
	public int requestAdminBoardUpdate(HttpServletRequest request) {

	    BoardDAO dao = BoardDAO.getInstance();

	    int num = Integer.parseInt(request.getParameter("num"));

	    String content = request.getParameter("content").trim();

	    String parentNumStr = request.getParameter("parent_num");
	    int parentNum = 0;

	    if (parentNumStr != null && !parentNumStr.equals("")) {
	        parentNum = Integer.parseInt(parentNumStr);
	    }

	    String subject;

	    if (parentNum != 0) {
	        // 댓글이면 제목 input이 없을 수 있으므로 내용을 제목으로도 저장
	        subject = content;

	        if (subject.length() > 100) {
	            subject = subject.substring(0, 100);
	        }
	    } else {
	        // 원글이면 제목 수정
	        subject = request.getParameter("subject").trim();
	    }

	    BoardDTO board = new BoardDTO();
	    board.setNum(num);
	    board.setSubject(subject);
	    board.setContent(content);

	    return dao.adminUpdateBoard(board);
	}
	
	
}
