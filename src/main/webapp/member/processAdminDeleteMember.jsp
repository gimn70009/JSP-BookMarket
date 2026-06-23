<%@ page language="java" contentType="text/html; charset=utf-8"
    pageEncoding="utf-8"%>
<%@ page import="java.sql.*" %>
<%@ include file="../dbconn.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<title>Insert title here</title>
</head>
<body>
<%
    String adminId = (String) session.getAttribute("sessionId");

    if (adminId == null || !adminId.equals("admin1")) {
        response.sendRedirect("loginMember.jsp");
        return;
    }

    String id = request.getParameter("id");

    if (id == null || id.trim().equals("")) {
        response.sendRedirect("adminMemberList.jsp");
        return;
    }

    if (id.equals("admin1")) {
        response.sendRedirect("adminMemberList.jsp");
        return;
    }

    PreparedStatement pstmt = null;

    try {
        String sql = "DELETE FROM member WHERE ID=?";
        pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, id);
        pstmt.executeUpdate();

        response.sendRedirect("adminMemberList.jsp");
    } catch (Exception e) {
        out.println("회원 삭제 오류: " + e.getMessage());
    } finally {
        if (pstmt != null) pstmt.close();
        if (conn != null) conn.close();
    }
%>
</body>
</html>