<%@ page contentType="text/html; charset=utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<%@ page import="mvc.model.BoardDTO"%>

<%
	BoardDTO notice = (BoardDTO) request.getAttribute("board");
	int num = ((Integer) request.getAttribute("num")).intValue();
	int nowpage = ((Integer) request.getAttribute("page")).intValue();
	
	String sessionId = (String) session.getAttribute("sessionId");
	boolean isOwner = sessionId != null && sessionId.equals(notice.getId());
	String readonly = isOwner ? "" : "readonly";
	boolean isReply = notice.getParentNum() != 0;
%>
<html>
<head>
<link rel="stylesheet" href="./resources/css/bootstrap.min.css" />
<title>Board</title>
</head>
<body>

<div class="container py-4">
	<jsp:include page="../menu.jsp" />
	
	 <div class="p-5 mb-4 bg-body-tertiary rounded-3">
      <div class="container-fluid py-5">
        <h1 class="display-5 fw-bold">게시판</h1>
        <p class="col-md-8 fs-4">Board</p>      
      </div>
    </div>



		<div class="row align-items-md-stretch   text-center">	 
		<form name="newUpdate" action="BoardUpdateAction.do?num=<%=notice.getNum()%>&pageNum=<%=nowpage%>"  method="post">
			<input type="hidden" name="parent_num" value="<%=notice.getParentNum()%>">
				<div class="mb-3 row">
				<label class="col-sm-2 control-label" >성명</label>
				<div class="col-sm-3">
					<input name="name" class="form-control"	value="<%=notice.getName()%>" readonly>
				</div>
			</div>
			<% if (!isReply) { %>
				<div class="mb-3 row">
					<label class="col-sm-2 control-label">제목</label>
					<div class="col-sm-5">
						<input name="subject" class="form-control" value="<%=notice.getSubject()%>" <%=readonly%>>
					</div>
				</div>
			<% } %>
			<div class="mb-3 row">
				<label class="col-sm-2 control-label"><%= isReply ? "댓글 내용" : "내용" %></label>
				<div class="col-sm-8" style="word-break: break-all;">
					<textarea name="content" class="form-control" cols="50" rows="5" <%=readonly%>><%=notice.getContent()%></textarea>
				</div>
			</div>
			
			<% if (isOwner) { %>
				<div class="mb-3 row">
					<label class="col-sm-2 control-label text-danger">
						<b>비밀번호 확인</b>
					</label>
					<div class="col-sm-4">
						<input name="passwd" type="password" class="form-control" maxlength="10" placeholder="비밀번호를 입력하세요." required>
					</div>
				</div>
			<% } %>

			<div class="mb-3 row">
				<div class="col-sm-offset-2 col-sm-10">

					<% if (isOwner) { %>
						<input type="submit" class="btn btn-danger" value="삭제" formaction="./BoardDeleteAction.do?num=<%=notice.getNum()%>&pageNum=<%=nowpage%>" onclick="return confirm('정말 삭제하시겠습니까?');">

						<input type="submit" class="btn btn-success" value="수정">
					<% } %>
					
					<% if (sessionId != null) { %>
						<a href="./BoardReplyForm.do?num=<%=notice.getNum()%>&pageNum=<%=nowpage%>" class="btn btn-warning">댓글쓰기</a>
					<% } %>

					<a href="./BoardListAction.do?pageNum=<%=nowpage%>" class="btn btn-primary">목록</a>
				</div>
			</div>
			
		</form>
	
	</div>
	<jsp:include page="../footer.jsp" />
	</div>
</body>
</html>


