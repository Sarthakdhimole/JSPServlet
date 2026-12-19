
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%@ include file="Header.jsp"%>
	<%
	String _succ = (String) request.getAttribute("successMsg");
	String _err = (String) request.getAttribute("errorMsg");
	%>
	<div align="center">
		<h2>Marksheet</h2>
		<h2 style="color: green"><%=_succ != null ? _succ : ""%></h2>
		<h2 style="color: red"><%=_err != null ? _err : ""%></h2>

		<form action="MarksheetCtl" method="post">
			<table>


				<tr>
					<th>Roll No</th>
					<td><input type="number" name="rollNo" value=""
						placeholder="enter your rollNo"></td>


				</tr>

				<tr>
					<th>Name</th>
					<td><input type="text" name="name" value=""
						placeholder="enter your name"></td>


				</tr>

				<tr>
					<th>Physics</th>
					<td><input type="number" name="physics" value=""
						placeholder="enter your number"></td>


				</tr>

				<tr>
					<th>Chemistry</th>
					<td><input type="number" name="chemistry" value=""
						placeholder="enter your number"></td>


				</tr>

				<tr>
					<th>Maths</th>
					<td><input type="number" name="maths" value=""
						placeholder="enter your number"></td>


				</tr>

				<tr>

					<th></th>
					<td><input type="submit" name="operation" value="Submit"></td>

				</tr>





			</table>



		</form>






	</div>
	<%@ include file="Footer.jsp"%>
</body>
</html>