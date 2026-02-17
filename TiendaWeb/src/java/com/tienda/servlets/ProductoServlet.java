/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.tienda.servlets;

import com.tienda.dao.ProductoDAO;
import com.tienda.model.Producto;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author moyac
 */
@WebServlet(name = "ProductoServlet", urlPatterns = {"/ProductoServlet"})
public class ProductoServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try(PrintWriter out = response.getWriter()) {
            
            String nombre = request.getParameter("nombre");
            String precioStr = request.getParameter("precio");
            String stockStr = request.getParameter("stock");
            
            double precio = Double.parseDouble(precioStr);
            int stock = Integer.parseInt(stockStr);
            
            Producto producto = new Producto(nombre, precio, stock);
            
            ProductoDAO dao = new ProductoDAO();
            boolean exito = dao.insertarProducto(producto);
            
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ProductoServlet</title>");
            out.println("</head>");
            out.println("<body>");
             if (exito) {
                out.println("<h1>" + producto.obtenerMensajeRegistro() + "</h1>");
                out.println("<p><strong>Nombre:</strong> " + producto.getNombre() + "</p>");
                out.println("<p><strong>Precio:</strong> $" + producto.getPrecio() + "</p>");
                out.println("<p><strong>Stock:</strong> " + producto.getStock() + "</p>");
            } else {
                out.println("<h1>Error al registrar el producto</h1>");
            }
            
            out.println("<br>");
            out.println("<a href='index.html'>Registrar otro producto</a> | ");
            out.println("<a href='lista.jsp'>Ver lista de productos</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
