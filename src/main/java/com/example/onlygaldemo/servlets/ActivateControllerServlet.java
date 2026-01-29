package com.example.onlygaldemo.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;


// no hecho del todo pero aqui deberia de ir la navegacion o procesos mas con la base de datos
@WebServlet("/procesar-activacion")
public class ActivateControllerServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String tipo = request.getParameter("tipo");

        request.setAttribute("mensaje",
                "La solución legal para '" + tipo + "' ha sido activada correctamente.");

        request.getRequestDispatcher("/views/activar.jsp").forward(request, response);
    }
}