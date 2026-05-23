<%@ page import="java.util.*, modelo.Cita" %>

<h1>Lista de citas</h1>

<table border="1">
<tr>
<th>ID</th><th>Paciente</th><th>Medico</th><th>Acción</th>
</tr>

<%
List<Cita> lista = (List<Cita>) request.getAttribute("datos");
for (Cita c : lista) {
%>
<tr>
<td><%= c.getId() %></td>
<td><%= c.getPaciente() %></td>
<td><%= c.getMedico() %></td>
<td>
<a href="CitaServlet?accion=eliminar&id=<%= c.getId() %>">Eliminar</a>
</td>
</tr>
<% } %>
</table>