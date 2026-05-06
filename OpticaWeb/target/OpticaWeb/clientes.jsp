<%@ page import="datos.BaseDatos" %>
<!DOCTYPE html>
<html>
<body>
<h2>Clientes</h2>

<form action="ClienteServlet" method="post">
    Nombre: <input type="text" name="nombre"><br>
    Documento: <input type="text" name="documento"><br>
    <input type="submit" value="Guardar">
</form>

<h3>Lista</h3>
<%
for (var c : BaseDatos.clientes) {
%>
    <p><%= c.getNombre() %> - <%= c.getDocumento() %></p>
<%
}
%>

</body>
</html>