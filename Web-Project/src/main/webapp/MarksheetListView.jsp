
<!DOCTYPE html>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@page import="com.rays.bean.MarksheetBean"%>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
	List<MarksheetBean> list = (List<MarksheetBean>) request.getAttribute("list");
	int pageNo = (int) request.getAttribute("pageNo");
	int pageSize = (int) request.getAttribute("pageSize");
	String errorMsg = (String) request.getAttribute("errorMsg");
	String succesMsg = (String) request.getAttribute("succesMsg");
	int index = ((pageNo - 1) * pageSize) + 1;
	Iterator<MarksheetBean> it = list.iterator();
	%>

	<%@ include file="Header.jsp"%>
	<div align="center">
		<h1>Marksheet List</h1>

		<form action="MarksheetListCtl" method="post">
			<input type="hidden" name="pageNo" value="<%=pageNo%>">

			<table>
				<tr>
					<th>Name</th>
					<td><input type="text" name="name" value=""
						placeholder="search by name"></td>
					<td><input type="submit" name="operation" value="search"></td>
				</tr>




			</table>

			<table border="1px" width="100%">

				<tr style="background: skyblue;">
					<th>delete</th>
					<th>S No.</th>
					<th>Roll No</th>
					<th>Name</th>
					<th>Physics</th>
					<th>Chemistry</th>
					<th>Maths</th>


				</tr>
				<%
				while (it.hasNext()) {
					MarksheetBean bean = it.next();
				%>

				<tr align="center" style="background: lightgrey;">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getRollNo()%></td>
					<td><%=bean.getName()%></td>
					<td><%=bean.getPhyics()%></td>
					<td><%=bean.getChe()%></td>
					<td><%=bean.getMaths()%></td>
				</tr>
				<%
				}
				%>

			</table>

			<table width="100%">

				<tr>
					<td><input type="submit" name="operation"
						<%=pageNo == 1 ? "disabled" : ""%> value="previous"></td>
					<td align="center"><input type="submit" name="operation"
						value="delete"></td>
					<td align="right"><input type="submit" name="operation"
						value="next" <%=list.size() < 5 ? "disabled" : ""%>></td>
				</tr>

			</table>

		</form>

	</div>

	<%@ include file="Footer.jsp"%>
</body> 
</html>