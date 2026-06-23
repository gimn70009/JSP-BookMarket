<%@ page contentType="text/html; charset=utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.util.*"%>
<%@ page import="mvc.model.BoardDTO"%>

<%
	String sessionId = (String) session.getAttribute("sessionId");

	if (sessionId == null || !sessionId.equals("admin1")) {
		response.sendRedirect(request.getContextPath() + "/member/loginMember.jsp");
		return;
	}

	List boardList = (List) request.getAttribute("boardlist");	
	int total_record = ((Integer) request.getAttribute("total_record")).intValue();
	int pageNum = ((Integer) request.getAttribute("pageNum")).intValue();
	int total_page = ((Integer) request.getAttribute("total_page")).intValue();
%>

<html>
<head>
<link rel="stylesheet" href="./resources/css/bootstrap.min.css" />
<title>Admin Board</title>
</head>

<body>
<div class="container py-4">

	<jsp:include page="../menu.jsp" />
	
	<div class="p-5 mb-4 bg-body-tertiary rounded-3">
		<div class="container-fluid py-5">
			<h1 class="display-5 fw-bold">관리자 게시판 관리</h1>
			<p class="col-md-8 fs-4">Admin Board</p>      
		</div>
	</div>
	
	<div class="row align-items-md-stretch text-center">	 	

		<form action="<c:url value="./AdminBoardListAction.do"/>" method="post">
	
			<div class="text-end"> 
				<span class="badge text-bg-success">전체 <%=total_record%>건</span>
			</div>
		
			<div style="padding-top: 20px">
				<table class="table table-hover text-center">
					<tr>
						<th>번호</th>
						<th>제목</th>
						<th>작성일</th>
						<th>조회</th>
						<th>글쓴이</th>
						<th>관리</th>
					</tr>

					<%
						for (int j = 0; j < boardList.size(); j++) {
							
							BoardDTO notice = (BoardDTO) boardList.get(j);
					%>

					<tr>
						<td><%=notice.getNum()%></td>

						<td style="text-align:left;">
							<a href="./BoardViewAction.do?num=<%=notice.getNum()%>&pageNum=<%=pageNum%>" 
							   style="margin-left:<%=notice.getReplyDepth() * 30%>px;">
								<%
									for (int k = 0; k < notice.getReplyDepth(); k++) {
										out.print("[Re]: ");
									}
								%>
								<%=notice.getSubject()%>
							</a>
						</td>

						<td><%=notice.getRegist_day()%></td>
						<td><%=notice.getHit()%></td>
						<td><%=notice.getName()%></td>

						<td>
							<a href="./AdminBoardUpdateForm.do?num=<%=notice.getNum()%>&pageNum=<%=pageNum%>"
							   class="btn btn-warning btn-sm">
								수정
							</a>

							<a href="./AdminBoardDeleteAction.do?num=<%=notice.getNum()%>&pageNum=<%=pageNum%>"
							   class="btn btn-danger btn-sm"
							   onclick="return confirm('정말 삭제하시겠습니까?');">
								삭제
							</a>
						</td>
					</tr>

					<%
						}
					%>

				</table>
			</div>

			<div align="center">
				<c:set var="pageNum" value="<%=pageNum%>" />

				<c:forEach var="i" begin="1" end="<%=total_page%>">
					<a href="<c:url value="./AdminBoardListAction.do?pageNum=${i}" />">
						<c:choose>
							<c:when test="${pageNum==i}">
								<font color='4C5317'><b> [${i}]</b></font>
							</c:when>
							<c:otherwise>
								<font color='4C5317'> [${i}]</font>
							</c:otherwise>
						</c:choose>
					</a>
				</c:forEach>
			</div>
			
			<div class="py-3" align="right">							
				<a href="./BoardListAction.do?pageNum=1" class="btn btn-secondary">
					일반 게시판으로
				</a>				
			</div>			

			<div align="left">				
				<select name="items" class="txt">
					<option value="subject">제목에서</option>
					<option value="content">본문에서</option>
					<option value="name">글쓴이에서</option>
				</select> 

				<input name="text" type="text" /> 
				<input type="submit" id="btnAdd" class="btn btn-primary" value="검색" />				
			</div>
			
		</form>			
	</div>

	<jsp:include page="../footer.jsp" />

</div>
</body>
</html>