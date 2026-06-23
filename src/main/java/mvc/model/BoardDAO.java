package mvc.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;


import mvc.database.DBConnection;

public class BoardDAO {

	private static BoardDAO instance;
	
	private BoardDAO() {
		
	}

	public static BoardDAO getInstance() {
		if (instance == null)
			instance = new BoardDAO();
		return instance;
	}	
	//board 테이블의 레코드 개수
	public int getListCount(String items, String text) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		int x = 0;

		String sql;
		
		if (items == null && text == null)
			sql = "select  count(*) from board";
		else
			sql = "SELECT   count(*) FROM board where " + items + " like '%" + text + "%'";
		
		try {
			conn = DBConnection.getConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();

			if (rs.next()) 
				x = rs.getInt(1);
			
		} catch (Exception ex) {
			System.out.println("getListCount() ����: " + ex);
		} finally {			
			try {				
				if (rs != null) 
					rs.close();							
				if (pstmt != null) 
					pstmt.close();				
				if (conn != null) 
					conn.close();												
			} catch (Exception ex) {
				throw new RuntimeException(ex.getMessage());
			}		
		}		
		return x;
	}
	//board 테이블의 레코드 가져오기
	public ArrayList<BoardDTO> getBoardList(int page, int limit, String items, String text) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		int total_record = getListCount(items, text );
		int start = (page - 1) * limit;
		int index = start + 1;

		String sql;

		if (items == null && text == null)
			sql = "select * from board ORDER BY group_num DESC, reply_step ASC";
		else
			sql = "SELECT  * FROM board where " + items + " like '%" + text + "%' ORDER BY num DESC ";

		ArrayList<BoardDTO> list = new ArrayList<BoardDTO>();
	
		try {
			conn = DBConnection.getConnection();
			
			
			pstmt = conn.prepareStatement(sql,ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
			rs = pstmt.executeQuery();
			
			while (rs.absolute(index)) {
				BoardDTO board = new BoardDTO();
				board.setNum(rs.getInt("num"));
				board.setId(rs.getString("id"));
				board.setName(rs.getString("name"));
				board.setSubject(rs.getString("subject"));
				board.setContent(rs.getString("content"));
				board.setRegist_day(rs.getString("regist_day"));
				board.setHit(rs.getInt("hit"));
				board.setIp(rs.getString("ip"));
				board.setPasswd(rs.getString("passwd"));
				board.setParentNum(rs.getInt("parent_num"));
				board.setGroupNum(rs.getInt("group_num"));
				board.setReplyStep(rs.getInt("reply_step"));
				board.setReplyDepth(rs.getInt("reply_depth"));
				list.add(board);
			
				
				if (index < (start + limit) && index <= total_record)
					index++;
				else
					break;
			}
			return list;
		} catch (Exception ex) {
			System.out.println("getBoardList() ���� : " + ex);
		} finally {
			try {
				if (rs != null) 
					rs.close();							
				if (pstmt != null) 
					pstmt.close();				
				if (conn != null) 
					conn.close();
			} catch (Exception ex) {
				throw new RuntimeException(ex.getMessage());
			}			
		}
		return null;
	}
	//member 테이블에서 인증된 id의 사용자명 가져오기
	public String getLoginNameById(String id) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;	

		String name=null;
		String sql = "select * from member where id = ? ";

		try {
			conn = DBConnection.getConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, id);
			rs = pstmt.executeQuery();

			if (rs.next()) 
				name = rs.getString("name");	
			
			return name;
		} catch (Exception ex) {
			System.out.println("getBoardByNum() ���� : " + ex);
		} finally {
			try {				
				if (rs != null) 
					rs.close();							
				if (pstmt != null) 
					pstmt.close();				
				if (conn != null) 
					conn.close();
			} catch (Exception ex) {
				throw new RuntimeException(ex.getMessage());
			}		
		}
		return null;
	}

	//board 테이블에 새로운 글 삽입하기
	public void insertBoard(BoardDTO board)  {

	    Connection conn = null;
	    PreparedStatement pstmt = null;
	    ResultSet rs = null;

	    try {
	        conn = DBConnection.getConnection();

	        // 일반 게시글 작성
	        if (board.getParentNum() == 0) {

	            String sql = "insert into board(id, name, subject, content, regist_day, hit, ip, passwd, parent_num, group_num, reply_step, reply_depth) "
	                       + "values(?, ?, ?, ?, ?, ?, ?, ?, 0, 0, 0, 0)";

	            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

	            pstmt.setString(1, board.getId());
	            pstmt.setString(2, board.getName());
	            pstmt.setString(3, board.getSubject());
	            pstmt.setString(4, board.getContent());
	            pstmt.setString(5, board.getRegist_day());
	            pstmt.setInt(6, board.getHit());
	            pstmt.setString(7, board.getIp());
	            pstmt.setString(8, board.getPasswd());

	            pstmt.executeUpdate();

	            rs = pstmt.getGeneratedKeys();

	            if (rs.next()) {
	                int newNum = rs.getInt(1);

	                sql = "update board set group_num=? where num=?";
	                pstmt = conn.prepareStatement(sql);
	                pstmt.setInt(1, newNum);
	                pstmt.setInt(2, newNum);
	                pstmt.executeUpdate();
	            }

	        } else {

	            // 댓글 또는 댓글의 댓글 작성
	            int parentNum = board.getParentNum();

	            String sql = "select group_num, reply_step, reply_depth from board where num=?";
	            pstmt = conn.prepareStatement(sql);
	            pstmt.setInt(1, parentNum);
	            rs = pstmt.executeQuery();

	            int groupNum = 0;
	            int parentStep = 0;
	            int parentDepth = 0;

	            if (rs.next()) {
	                groupNum = rs.getInt("group_num");
	                parentStep = rs.getInt("reply_step");
	                parentDepth = rs.getInt("reply_depth");
	            }

	            // 부모 글 아래에 새 댓글이 들어가야 하므로 기존 순서를 뒤로 밀기
	            sql = "update board set reply_step = reply_step + 1 "
	                + "where group_num=? and reply_step > ?";
	            pstmt = conn.prepareStatement(sql);
	            pstmt.setInt(1, groupNum);
	            pstmt.setInt(2, parentStep);
	            pstmt.executeUpdate();

	            sql = "insert into board(id, name, subject, content, regist_day, hit, ip, passwd, parent_num, group_num, reply_step, reply_depth) "
	                + "values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

	            pstmt = conn.prepareStatement(sql);

	            pstmt.setString(1, board.getId());
	            pstmt.setString(2, board.getName());
	            pstmt.setString(3, board.getSubject());
	            pstmt.setString(4, board.getContent());
	            pstmt.setString(5, board.getRegist_day());
	            pstmt.setInt(6, board.getHit());
	            pstmt.setString(7, board.getIp());
	            pstmt.setString(8, board.getPasswd());
	            pstmt.setInt(9, parentNum);
	            pstmt.setInt(10, groupNum);
	            pstmt.setInt(11, parentStep + 1);
	            pstmt.setInt(12, parentDepth + 1);

	            pstmt.executeUpdate();
	        }

	    } catch (Exception ex) {
	        System.out.println("insertBoard() 오류 : " + ex);
	    } finally {
	        try {
	            if (rs != null) rs.close();
	            if (pstmt != null) pstmt.close();
	            if (conn != null) conn.close();
	        } catch (Exception ex) {
	            throw new RuntimeException(ex.getMessage());
	        }
	    }
	}
	//선택된 글의 조회 수 증가시키기
	public void updateHit(int num) {

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		try {
			conn = DBConnection.getConnection();

			String sql = "select hit from board where num = ? ";
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, num);
			rs = pstmt.executeQuery();
			int hit = 0;

			if (rs.next())
				hit = rs.getInt("hit") + 1;
		

			sql = "update board set hit=? where num=?";
			pstmt = conn.prepareStatement(sql);		
			pstmt.setInt(1, hit);
			pstmt.setInt(2, num);
			pstmt.executeUpdate();
		} catch (Exception ex) {
			System.out.println("updateHit() ���� : " + ex);
		} finally {
			try {
				if (rs != null) 
					rs.close();							
				if (pstmt != null) 
					pstmt.close();				
				if (conn != null) 
					conn.close();
			} catch (Exception ex) {
				throw new RuntimeException(ex.getMessage());
			}			
		}
	}
	
	//선택된 글 상세 내용 가져오기
	public BoardDTO getBoardByNum(int num, int page) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		BoardDTO board = null;

		updateHit(num);
		String sql = "select * from board where num = ? ";

		try {
			conn = DBConnection.getConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, num);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				board = new BoardDTO();
				board.setNum(rs.getInt("num"));
				board.setId(rs.getString("id"));
				board.setName(rs.getString("name"));
				board.setSubject(rs.getString("subject"));
				board.setContent(rs.getString("content"));
				board.setRegist_day(rs.getString("regist_day"));
				board.setHit(rs.getInt("hit"));
				board.setIp(rs.getString("ip"));
				board.setPasswd(rs.getString("passwd"));
			    board.setParentNum(rs.getInt("parent_num"));
			    board.setGroupNum(rs.getInt("group_num"));
			    board.setReplyStep(rs.getInt("reply_step"));
			    board.setReplyDepth(rs.getInt("reply_depth"));
			}
			
			return board;
		} catch (Exception ex) {
			System.out.println("getBoardByNum() ���� : " + ex);
		} finally {
			try {
				if (rs != null) 
					rs.close();							
				if (pstmt != null) 
					pstmt.close();				
				if (conn != null) 
					conn.close();
			} catch (Exception ex) {
				throw new RuntimeException(ex.getMessage());
			}		
		}
		return null;
	}
	//선택된 글 내용 수정하기
	public int updateBoard(BoardDTO board) {

	    Connection conn = null;
	    PreparedStatement pstmt = null;

	    int result = 0;

	    try {
	        String sql = "update board set subject=?, content=? "
	                   + "where num=? and id=? and name=? and passwd=?";

	        conn = DBConnection.getConnection();
	        pstmt = conn.prepareStatement(sql);

	        pstmt.setString(1, board.getSubject());
	        pstmt.setString(2, board.getContent());
	        pstmt.setInt(3, board.getNum());
	        pstmt.setString(4, board.getId());
	        pstmt.setString(5, board.getName());
	        pstmt.setString(6, board.getPasswd());

	        result = pstmt.executeUpdate();

	    } catch (Exception ex) {
	        System.out.println("updateBoard() 오류 : " + ex);
	    } finally {
	        try {
	            if (pstmt != null) pstmt.close();
	            if (conn != null) conn.close();
	        } catch (Exception ex) {
	            throw new RuntimeException(ex.getMessage());
	        }
	    }

	    return result;
	}
	//선택된 글 삭제하기
	public int deleteBoard(int num, String id, String name, String passwd) {

	    Connection conn = null;
	    PreparedStatement pstmt = null;
	    ResultSet rs = null;

	    int result = 0;

	    try {
	        conn = DBConnection.getConnection();

	        // 1. 삭제하려는 글이 로그인한 작성자의 글이고 비밀번호가 맞는지 확인
	        String sql = "select group_num, reply_step, reply_depth "
	                   + "from board "
	                   + "where num=? and id=? and name=? and passwd=?";

	        pstmt = conn.prepareStatement(sql);
	        pstmt.setInt(1, num);
	        pstmt.setString(2, id);
	        pstmt.setString(3, name);
	        pstmt.setString(4, passwd);

	        rs = pstmt.executeQuery();

	        if (!rs.next()) {
	            return 0;
	        }

	        int groupNum = rs.getInt("group_num");
	        int replyStep = rs.getInt("reply_step");
	        int replyDepth = rs.getInt("reply_depth");

	        // 2. 삭제 범위 찾기
	        // 같은 그룹에서 현재 글보다 아래에 있으면서,
	        // 현재 글과 같거나 더 얕은 깊이가 나오는 지점 전까지가 자식 댓글들임
	        int endStep = -1;

	        sql = "select min(reply_step) "
	            + "from board "
	            + "where group_num=? and reply_step>? and reply_depth<=?";

	        pstmt = conn.prepareStatement(sql);
	        pstmt.setInt(1, groupNum);
	        pstmt.setInt(2, replyStep);
	        pstmt.setInt(3, replyDepth);

	        rs = pstmt.executeQuery();

	        if (rs.next()) {
	            endStep = rs.getInt(1);
	        }

	        // 3. 실제 삭제
	        if (endStep == 0) {
	            // 뒤에 더 이상 같은 레벨 글이 없으면 끝까지 삭제
	            sql = "delete from board "
	                + "where group_num=? and reply_step>=?";
	            pstmt = conn.prepareStatement(sql);
	            pstmt.setInt(1, groupNum);
	            pstmt.setInt(2, replyStep);
	        } else {
	            // 현재 글부터 다음 같은 레벨 글 전까지 삭제
	            sql = "delete from board "
	                + "where group_num=? and reply_step>=? and reply_step<?";
	            pstmt = conn.prepareStatement(sql);
	            pstmt.setInt(1, groupNum);
	            pstmt.setInt(2, replyStep);
	            pstmt.setInt(3, endStep);
	        }

	        result = pstmt.executeUpdate();

	    } catch (Exception ex) {
	        System.out.println("deleteBoard() 오류 : " + ex);
	    } finally {
	        try {
	            if (rs != null) rs.close();
	            if (pstmt != null) pstmt.close();
	            if (conn != null) conn.close();
	        } catch (Exception ex) {
	            throw new RuntimeException(ex.getMessage());
	        }
	    }

	    return result;
	}
	
	// 관리자가 선택한 글 삭제하기
	public int adminDeleteBoard(int num) {

	    Connection conn = null;
	    PreparedStatement pstmt = null;
	    ResultSet rs = null;

	    int result = 0;

	    try {
	        conn = DBConnection.getConnection();

	        // 1. 삭제할 글의 group_num, reply_step, reply_depth 가져오기
	        String sql = "select group_num, reply_step, reply_depth "
	                   + "from board "
	                   + "where num=?";

	        pstmt = conn.prepareStatement(sql);
	        pstmt.setInt(1, num);
	        rs = pstmt.executeQuery();

	        if (!rs.next()) {
	            return 0;
	        }

	        int groupNum = rs.getInt("group_num");
	        int replyStep = rs.getInt("reply_step");
	        int replyDepth = rs.getInt("reply_depth");

	        // 2. 삭제 범위 찾기
	        // 같은 그룹에서 현재 글보다 아래에 있으면서,
	        // 현재 글과 같거나 더 얕은 깊이의 글이 나오기 전까지 삭제
	        int endStep = -1;

	        sql = "select min(reply_step) "
	            + "from board "
	            + "where group_num=? and reply_step>? and reply_depth<=?";

	        pstmt = conn.prepareStatement(sql);
	        pstmt.setInt(1, groupNum);
	        pstmt.setInt(2, replyStep);
	        pstmt.setInt(3, replyDepth);

	        rs = pstmt.executeQuery();

	        if (rs.next()) {
	            endStep = rs.getInt(1);
	        }

	        // 3. 실제 삭제
	        if (endStep == 0) {
	            sql = "delete from board "
	                + "where group_num=? and reply_step>=?";

	            pstmt = conn.prepareStatement(sql);
	            pstmt.setInt(1, groupNum);
	            pstmt.setInt(2, replyStep);

	        } else {
	            sql = "delete from board "
	                + "where group_num=? and reply_step>=? and reply_step<?";

	            pstmt = conn.prepareStatement(sql);
	            pstmt.setInt(1, groupNum);
	            pstmt.setInt(2, replyStep);
	            pstmt.setInt(3, endStep);
	        }

	        result = pstmt.executeUpdate();

	    } catch (Exception ex) {
	        System.out.println("adminDeleteBoard() 오류 : " + ex);
	    } finally {
	        try {
	            if (rs != null) rs.close();
	            if (pstmt != null) pstmt.close();
	            if (conn != null) conn.close();
	        } catch (Exception ex) {
	            throw new RuntimeException(ex.getMessage());
	        }
	    }

	    return result;
	}
	
	// 관리자가 선택한 글 수정하기
	public int adminUpdateBoard(BoardDTO board) {

	    Connection conn = null;
	    PreparedStatement pstmt = null;

	    int result = 0;

	    try {
	        conn = DBConnection.getConnection();

	        String sql = "update board set subject=?, content=? where num=?";

	        pstmt = conn.prepareStatement(sql);
	        pstmt.setString(1, board.getSubject());
	        pstmt.setString(2, board.getContent());
	        pstmt.setInt(3, board.getNum());

	        result = pstmt.executeUpdate();

	    } catch (Exception ex) {
	        System.out.println("adminUpdateBoard() 오류 : " + ex);
	    } finally {
	        try {
	            if (pstmt != null) pstmt.close();
	            if (conn != null) conn.close();
	        } catch (Exception ex) {
	            throw new RuntimeException(ex.getMessage());
	        }
	    }

	    return result;
	}
}
