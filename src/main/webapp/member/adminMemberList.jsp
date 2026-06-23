<%@ page language="java" contentType="text/html; charset=utf-8"
    pageEncoding="utf-8"%>
<%@ page import="java.sql.*" %>
<%@ include file="../dbconn.jsp" %>

<%
    String adminId = (String) session.getAttribute("sessionId");

    if (adminId == null || !adminId.equals("admin1")) {
        response.sendRedirect("loginMember.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<title>회원 관리</title>
<link href="../resources/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container py-4">
    <%@ include file="../menu.jsp" %>

    <div class="p-5 mb-4 bg-body-tertiary rounded-3">
        <h1 class="display-5 fw-bold">회원 관리</h1>
        <p class="col-md-8 fs-4">관리자 전용 회원 조회, 수정, 삭제 페이지입니다.</p>
    </div>

    <table class="table table-hover">
        <tr>
            <th>아이디</th>
            <th>이름</th>
            <th>성별</th>
            <th>생년월일</th>
            <th>이메일</th>
            <th>전화번호</th>
            <th>주소</th>
            <th>관리</th>
        </tr>

        <%
            PreparedStatement pstmt = null;
            ResultSet rs = null;

            String sql = "SELECT * FROM member";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
        %>
        <tr>
            <td><%= rs.getString("id") %></td>
            <td><%= rs.getString("name") %></td>
            <td><%= rs.getString("gender") %></td>
            <td><%= rs.getString("birth") %></td>
            <td><%= rs.getString("mail") %></td>
            <td><%= rs.getString("phone") %></td>
            <td><%= rs.getString("address") %></td>
            
            <td>
    	<%
        	String memberId = rs.getString("id");
    	%>

    	<a href="adminUpdateMember.jsp?id=<%= memberId %>" class="btn btn-sm btn-success">수정</a>

    	<%
        	if (!memberId.equals("admin1")) {
    	%>
        <a href="processAdminDeleteMember.jsp?id=<%= memberId %>"
           class="btn btn-sm btn-danger"
           onclick="return confirm('정말 삭제하시겠습니까?');">삭제</a>
    	<%
        	}
    	%>
</td>
        </tr>
        <%
            }

            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
            if (conn != null) conn.close();
        %>
    </table>
</div>
</body>
</html>