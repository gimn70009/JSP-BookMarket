<%@ page contentType="text/html; charset=utf-8"%>
<%@ page import="mvc.model.BoardDTO"%>

<%
    String sessionId = (String) session.getAttribute("sessionId");

    if (sessionId == null || !sessionId.equals("admin1")) {
        response.sendRedirect(request.getContextPath() + "/member/loginMember.jsp");
        return;
    }

    BoardDTO board = (BoardDTO) request.getAttribute("board");
    int pageNum = ((Integer) request.getAttribute("page")).intValue();
%>

<html>
<head>
<link rel="stylesheet" href="./resources/css/bootstrap.min.css" />
<title>관리자 게시글 수정</title>
</head>

<body>
<div class="container py-4">

    <jsp:include page="../menu.jsp" />

    <div class="p-5 mb-4 bg-body-tertiary rounded-3">
        <div class="container-fluid py-5">
            <h1 class="display-5 fw-bold">관리자 게시글 수정</h1>
            <p class="col-md-8 fs-4">Admin Board Update</p>
        </div>
    </div>

    <form action="./AdminBoardUpdateAction.do" method="post">

        <input type="hidden" name="num" value="<%=board.getNum()%>">
        <input type="hidden" name="pageNum" value="<%=pageNum%>">
        <input type="hidden" name="parent_num" value="<%=board.getParentNum()%>">

        <div class="mb-3 row">
            <label class="col-sm-2 control-label">작성자</label>
            <div class="col-sm-4">
                <input name="name" type="text" class="form-control"
                       value="<%=board.getName()%>" readonly>
            </div>
        </div>

        <%
            if (board.getParentNum() == 0) {
        %>
        <div class="mb-3 row">
            <label class="col-sm-2 control-label">제목</label>
            <div class="col-sm-8">
                <input name="subject" type="text" class="form-control"
                       value="<%=board.getSubject()%>">
            </div>
        </div>
        <%
            }
        %>

        <div class="mb-3 row">
            <label class="col-sm-2 control-label">내용</label>
            <div class="col-sm-8">
                <textarea name="content" cols="50" rows="5"
                          class="form-control"><%=board.getContent()%></textarea>
            </div>
        </div>

        <div class="mb-3 row">
            <div class="col-sm-offset-2 col-sm-10">
                <input type="submit" class="btn btn-primary" value="수정">
                <a href="./AdminBoardListAction.do?pageNum=<%=pageNum%>" class="btn btn-secondary">
                    취소
                </a>
            </div>
        </div>

    </form>

    <jsp:include page="../footer.jsp" />

</div>
</body>
</html>