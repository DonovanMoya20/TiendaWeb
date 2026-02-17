/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.dao;

import com.tienda.model.Database;
import com.tienda.model.Producto;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author moyac
 */
public class ProductoDAO {
    public boolean insertarProducto(Producto producto) {
        Connection conn = null;
        Statement stmt = null;
        boolean exito = false;
        
        try {
            conn = Database.getConnection();
            stmt = conn.createStatement();
            
            String sql = "INSERT INTO productos (nombre, precio, stock) VALUES ('" 
                        + producto.getNombre() + "', " 
                        + producto.getPrecio() + ", " 
                        + producto.getStock() + ")";
            
            int filasAfectadas = stmt.executeUpdate(sql);
            exito = (filasAfectadas > 0);
            
            if (exito) {
                System.out.println("Producto insertado: " + producto.getNombre());
            }
            
        } catch (SQLException e) {
            System.err.println("Error al insertar producto");
            e.printStackTrace();
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conn != null) Database.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return exito;
    }
    
    public ArrayList<Producto> obtenerProductos() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        ArrayList<Producto> productos = new ArrayList<Producto>();
        
        try {
            conn = Database.getConnection();
            stmt = conn.createStatement();
            
            String sql = "SELECT * FROM productos ORDER BY id ASC";
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Producto producto = new Producto(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getDouble("precio"),
                    rs.getInt("stock")
                );
                productos.add(producto);
            }
            
            System.out.println("Se obtuvieron " + productos.size() + " productos");
            
        } catch (SQLException e) {
            System.err.println("Error al consultar productos");
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) Database.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return productos;
    }
}
