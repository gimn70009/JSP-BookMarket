<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ page import="java.sql.*" %>
<%@ page errorPage="exceptionNoBookId.jsp" %>
<%@ include file="dbconn.jsp" %>

<%
    request.setCharacterEncoding("utf-8");

    String id = request.getParameter("id");

    PreparedStatement pstmt = null;
    ResultSet rs = null;

    String sql = "SELECT * FROM book WHERE b_id = ?";
    pstmt = conn.prepareStatement(sql);
    pstmt.setString(1, id);

    rs = pstmt.executeQuery();

    if (!rs.next()) {
        response.sendRedirect("exceptionNoBookId.jsp?id=" + id);
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="./resources/css/bootstrap.min.css"/>
<title>도서 상세 정보</title>

<script type="text/javascript">
    function addToCart() {
        if (confirm("도서를 장바구니에 추가하시겠습니까?")) {
            document.addForm.submit();
        } else {
            document.addForm.reset();
        }
    }
</script>
</head>

<body>
<div class="container py-4">

    <%@ include file="menu.jsp" %>

    <div class="p-5 mb-4 bg-body-tertiary rounded-3">
        <div class="container-fluid py-5">
            <h1 class="display-5 fw-bold">도서정보</h1>
            <p class="col-md-8 fs-4">BookInfo</p>
        </div>
    </div>

    <div class="row align-items-md-stretch">
        <div class="col-md-5">
            <img src="./resources/images/<%=rs.getString("b_filename")%>" style="width:70%">
        </div>

        <div class="col-md-6">
            <h3><b><%=rs.getString("b_name")%></b></h3>

            <p><%=rs.getString("b_description")%></p>

            <p>
                <b>도서코드 : </b>
                <span class="badge text-bg-danger">
                    <%=rs.getString("b_id")%>
                </span>
            </p>

            <p><b>저자</b> : <%=rs.getString("b_author")%></p>
            <p><b>출판사</b> : <%=rs.getString("b_publisher")%></p>
            <p><b>출판일</b> : <%=rs.getString("b_releaseDate")%></p>
            <p><b>분류</b> : <%=rs.getString("b_category")%></p>
            <p><b>재고수</b> : <%=rs.getString("b_unitsInStock")%></p>

            <h4><%=rs.getString("b_unitPrice")%>원</h4>

            <p>
            <form name="addForm" action="./addCart.jsp?id=<%=rs.getString("b_id")%>" method="post">
                <a href="#" class="btn btn-info" onclick="addToCart()">도서주문 &raquo;</a>
                <a href="./cart.jsp" class="btn btn-warning">장바구니 &raquo;</a>
                <a href="./books.jsp" class="btn btn-secondary">도서목록 &raquo;</a>
            </form>
            </p>
        </div>
    </div>

    <%
        if (rs != null)
            rs.close();

        if (pstmt != null)
            pstmt.close();

        if (conn != null)
            conn.close();
    %>

    <jsp:include page="footer.jsp" />

</div>
</body>
</html>