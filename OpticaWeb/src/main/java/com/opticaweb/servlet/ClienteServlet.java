/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.opticaweb.servlet;

import com.opticaweb.datos.BaseDatos;
import com.opticaweb.modelo.Cliente;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class ClienteServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String documento = request.getParameter("documento");

        Cliente cliente = new Cliente(nombre, documento);

        BaseDatos.clientes.add(cliente);

        response.sendRedirect("clientes.jsp");
    }
}