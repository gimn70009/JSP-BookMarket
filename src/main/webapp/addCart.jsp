<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.sql.*" %>
<%@ page import="dto.Book" %>
<%@ include file="dbconn.jsp" %>

<%
    request.setCharacterEncoding("utf-8");

    String id = request.getParameter("id");

    if (id == null || id.trim().equals("")) {
        response.sendRedirect("books.jsp");
        return;
    }

    PreparedStatement pstmt = null;
    ResultSet rs = null;

    Book goods = null;

    String sql = "SELECT * FROM book WHERE b_id = ?";
    pstmt = conn.prepareStatement(sql);
    pstmt.setString(1, id);
    rs = pstmt.executeQuery();

    if (rs.next()) {
        goods = new Book();

        goods.setBookId(rs.getString("b_id"));
        goods.setName(rs.getString("b_name"));
        goods.setUnitPrice(rs.getInt("b_unitPrice"));
        goods.setAuthor(rs.getString("b_author"));
        goods.setDescription(rs.getString("b_description"));
        goods.setPublisher(rs.getString("b_publisher"));
        goods.setCategory(rs.getString("b_category"));
        goods.setUnitsInStock(rs.getLong("b_unitsInStock"));
        goods.setReleaseDate(rs.getString("b_releaseDate"));
        goods.setCondition(rs.getString("b_condition"));
        goods.setFilename(rs.getString("b_fileName"));
    }

    if (rs != null)
        rs.close();

    if (pstmt != null)
        pstmt.close();

    if (conn != null)
        conn.close();

    if (goods == null) {
        response.sendRedirect("exceptionNoBookId.jsp?id=" + id);
        return;
    }

    ArrayList<Book> list = (ArrayList<Book>) session.getAttribute("cartlist");

    if (list == null) {
        list = new ArrayList<Book>();
        session.setAttribute("cartlist", list);
    }

    int cnt = 0;

    for (int i = 0; i < list.size(); i++) {
        Book goodsQnt = list.get(i);

        if (goodsQnt.getBookId().equals(id)) {
            cnt++;
            int orderQuantity = goodsQnt.getQuantity() + 1;
            goodsQnt.setQuantity(orderQuantity);
        }
    }

    if (cnt == 0) {
        goods.setQuantity(1);
        list.add(goods);
    }

    response.sendRedirect("book.jsp?id=" + id);
    return;
%>