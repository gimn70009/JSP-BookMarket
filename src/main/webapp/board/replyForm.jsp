<%@ page contentType="text/html; charset=utf-8"%>
<%@ page import="mvc.model.BoardDTO"%>

<%
	BoardDTO notice = (BoardDTO) request.getAttribute("board");
	int nowpage = ((Integer) request.getAttribute("page")).intValue();

	String sessionId = (String) session.getAttribute("sessionId");

	if (sessionId == null) {
		response.sendRedirect(request.getContextPath() + "/loginMember.jsp");
		return;
	}
%>

<html>
<head>
<link rel="stylesheet" href="./resources/css/bootstrap.min.css" />
<title>댓글 작성</title>
</head>
<body>

<div class="container py-4">
	<jsp:include page="../menu.jsp" />

	<div class="p-5 mb-4 bg-body-tertiary rounded-3">
		<div class="container-fluid py-5">
			<h1 class="display-5 fw-bold">댓글 작성</h1>
			<p class="col-md-8 fs-4">Reply</p>
		</div>
	</div>

	<div class="row align-items-md-stretch text-center">

		<form name="replyForm" action="./BoardReplyAction.do" method="post">
			<input type="hidden" name="parent_num" value="<%=notice.getNum()%>">
			<input type="hidden" name="pageNum" value="<%=nowpage%>">

			<div class="mb-3 row">
				<label class="col-sm-2 control-label">부모 글 제목</label>
				<div class="col-sm-5">
					<input class="form-control" value="<%=notice.getSubject()%>" readonly>
				</div>
			</div>

			<div class="mb-3 row">
				<label class="col-sm-2 control-label">작성자</label>
				<div class="col-sm-3">
					<input class="form-control" value="<%=sessionId%>" readonly>
				</div>
			</div>

			<div class="mb-3 row">
				<label class="col-sm-2 control-label">댓글 내용</label>
				<div class="col-sm-8">
					<textarea name="content" class="form-control" cols="50" rows="5" placeholder="댓글 내용을 입력하세요." required></textarea>
				</div>
			</div>

			<div class="mb-3 row">
				<label class="col-sm-2 control-label">비밀번호</label>
				<div class="col-sm-4">
					<input name="passwd" type="password" class="form-control" maxlength="10" placeholder="댓글 비밀번호" required>
				</div>
			</div>

			<div class="mb-3 row">
				<div class="col-sm-offset-2 col-sm-10">
					<input type="submit" class="btn btn-warning" value="댓글 등록">
					<a href="./BoardViewAction.do?num=<%=notice.getNum()%>&pageNum=<%=nowpage%>" class="btn btn-primary">취소</a>
				</div>
			</div>
		</form>

	</div>

	<jsp:include page="../footer.jsp" />
</div>

</body>
</html>