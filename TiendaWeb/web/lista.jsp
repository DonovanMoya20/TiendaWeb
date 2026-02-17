<%-- 
    Document   : lista
    Created on : 16 feb 2026, 11:49:11 p. m.
    Author     : moyac
--%>

<%@page contentType="text/html" pageEncoding="UTF-8" language="java" %>
<%@ page import="com.tienda.model.Producto" %>
<%@ page import="com.tienda.dao.ProductoDAO" %>
<%@ page import="java.util.ArrayList" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lista de Productos</title>
    </head>
    <body>
        <h2>Lista de Productos</h2>

        <%
            ProductoDAO dao = new ProductoDAO();
            ArrayList<Producto> productos = dao.obtenerProductos();
        %>

        <p>Total de productos: <strong><%= productos.size() %></strong></p>

        <%
            if (productos.isEmpty()) {
        %>
            <p>No hay productos registrados.</p>
        <%
             } else {
        %>
            <table border="1">
                <tr>
                    <th>ID</th>
                    <th>Nombre</th>
                    <th>Precio</th>
                    <th>Stock</th>
                </tr>
        <%
            for (int i = 0; i < productos.size(); i++) {
                Producto p = productos.get(i);
        %>
                <tr>
                    <td><%= p.getId() %></td>
                    <td><%= p.getNombre() %></td>
                    <td>$<%= p.getPrecio() %></td>
                    <td><%= p.getStock() %></td>
                </tr>
        <%
             }
        %>
            </table>
        <%
       }
    %>

<br>
<a href="index.html">Registrar producto</a> | 
<a href="lista.jsp">Actualizar lista</a>
    </body>
</html>
