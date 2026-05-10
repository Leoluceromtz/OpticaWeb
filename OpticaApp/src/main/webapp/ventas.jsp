<%@ page import="datos.BaseDatos" %>
<!DOCTYPE html>
<html>
<body>
<h2>Ventas</h2>

<form action="VentaServlet" method="post">
    Cliente: <input type="text" name="cliente"><br>
    Producto: <input type="text" name="producto"><br>
    <input type="submit" value="Registrar">
</form>

<h3>Lista</h3>
<%
for (var v : BaseDatos.ventas) {
%>
    <p><%= v.getCliente() %> compró <%= v.getProducto() %></p>
<%
}
%>

</body>
</html>