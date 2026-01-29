package com.example.onlygaldemo.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;


// Intento de navegacion
@WebServlet("/app")
public class ControllerServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            request.getRequestDispatcher("/views/index.jsp").forward(request, response);
            return;
        }

        switch (action) {
            case "activar":
                request.getRequestDispatcher("/views/activar.jsp").forward(request, response);
                break;

            default:
                response.sendRedirect(request.getContextPath() + "/app");
        }
    }
}
