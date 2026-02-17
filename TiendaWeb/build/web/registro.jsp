<%-- 
    Document   : registro
    Created on : 16 feb 2026, 11:48:44 p. m.
    Author     : moyac
--%>

<%@page contentType="text/html" pageEncoding="UTF-8" language="java"%>
<%@ page import="com.tienda.model.Producto" %>
<%@ page import="com.tienda.dao.ProductoDAO" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Registro de Producto</title>
    </head>
    <body>
        <%
    String nombre = request.getParameter("nombre");
    String precioStr = request.getParameter("precio");
    String stockStr = request.getParameter("stock");

    if (nombre != null && precioStr != null && stockStr != null) {
        double precio = Double.parseDouble(precioStr);
        int stock = Integer.parseInt(stockStr);

        Producto producto = new Producto(nombre, precio, stock);
        ProductoDAO dao = new ProductoDAO();
        boolean exito = dao.insertarProducto(producto);

        if (exito) {
        %>
            <h1><%= producto.obtenerMensajeRegistro() %></h1>
            <p><strong>Nombre:</strong> <%= producto.getNombre() %></p>
            <p><strong>Precio:</strong> $<%= producto.getPrecio() %></p>
            <p><strong>Stock:</strong> <%= producto.getStock() %></p>
        <%
        } else {
        %>
            <h1>Error al registrar el producto</h1>
        <%
        }
        } else {
        %>
        <h2>No se recibieron datos. 
            <a href="index.html">Volver al formulario</a>
        </h2>
        <%
        }
        %>

    <br>
    <a href="index.html">Registrar otro producto</a> | 
    <a href="lista.jsp">Ver lista de productos</a>
    </body>
</html>
