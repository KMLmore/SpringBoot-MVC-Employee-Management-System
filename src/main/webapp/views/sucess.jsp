<%@page import="com.cjc.app.model.Employee"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>

<script type="text/javascript">
	/* 
	 java made public void deleteData()-ase methos astat
	 javascript madhe-public void chya jagi 'function' as lehetat
	 */
	function deleteData() {
		alert("DELETE function called here.....")

	}
	function editData() {
		alert("EDIT function called here.....")

	}
</script>



</head>
<body>

	<h1>success!!!!!!!!!!</h1>
	<%
		/* to import list and employee->press ctrl space */
		List<Employee> list = (List<Employee>) request.getAttribute("data");
	%>

	<form name="myform">

		<table border="3px" align="center">
			<thead>
				<tr rowspan="25">
					<th>SELECT</th>
					<th>EMPLOYEE ID</th>
					<TH>FULL NAME</th>
					<TH>DESIGNATION</th>
					<TH>SALARY</th>
					<TH>GENDER</th>
					<TH>MOB NO</th>
					<TH>BIRTHDATE</th>
					<th>USERNAME</th>
					<th>PASSWORD</th>

				</TR>
			</thead>

			<tbody>
				<%
					for (Employee emp : list) {
				%>

				<tr>
					<td><input type="radio" name="eid" value=<%=emp.getEid()%>></td>
					<td><%=emp.getEid()%></td>
					<td><%=emp.getFullname()%></td>
					<td><%=emp.getDesignation()%></td>
					<td><%=emp.getSalary()%></td>
					<td><%=emp.getGender()%></td>
					<td><%=emp.getMobileNo()%></td>
					<td><%=emp.getBirthDate()%></td>
					<td><%=emp.getUserName()%></td>
					<td><%=emp.getPassword()%></td>
				</tr>

				<%
					}
				%>
			</tbody>
		</table>
		<br>
		<div align="center">
			<button style="background-color: red; color: white;"
				onclick="deleteData()">DELETE</button>
			&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<button style="background-color: blue; color: white;"
				onclick="editData()">EDIT</button>
		</div>


	</form>
</body>
</html>