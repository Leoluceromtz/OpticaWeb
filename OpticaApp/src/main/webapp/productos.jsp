<%@ page import="datos.BaseDatos" %>
<!DOCTYPE html>
<html>
<body>
<h2>Productos</h2>

<form action="ProductoServlet" method="post">
    Nombre: <input type="text" name="nombre"><br>
    Precio: <input type="text" name="precio"><br>
    <input type="submit" value="Guardar">
</form>

<h3>Lista</h3>
<%
for (var p : BaseDatos.productos) {
%>
    <p><%= p.getNombre() %> - $<%= p.getPrecio() %></p>
<%
}
%>

</body>
</html>