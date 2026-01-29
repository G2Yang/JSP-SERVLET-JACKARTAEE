package com.example.onlygaldemo.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/data")
public class DataServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String dato = req.getParameter("dato");
            if (dato == null || dato.trim().isEmpty()) {
                resp.setContentType("text/html;charset=UTF-8");
                try (PrintWriter out = resp.getWriter()) {
                    out.println("<script>alert('No se ha enviado ningún dato'); history.back();</script>");
                }
                return;
            }
            synchronized (getServletContext()) {
                List<String> datos = (List<String>) getServletContext().getAttribute("datos");
                if (datos == null) {
                    datos = new ArrayList<>();
                    getServletContext().setAttribute("datos", datos);
                }
                datos.add(dato);
            }
            resp.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = resp.getWriter()) {
                out.println("<script>alert('Enviado correctamente'); window.location='" + req.getContextPath() + "/index.jsp';</script>");
            }
        } catch (Exception e) {
            resp.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = resp.getWriter()) {
                out.println("<script>alert('Ha ocurrido un error inesperado'); history.back();</script>");
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            List<String> datos = (List<String>) getServletContext().getAttribute("datos");
            resp.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = resp.getWriter()) {
                out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Datos</title></head><body>");
                if (datos == null || datos.isEmpty()) {
                    out.println("<p><strong>No hay datos</strong></p>");
                } else {
                    out.println("<ul>");
                    for (String d : datos) {
                        out.println("<li>" + escapeHtml(d) + "</li>");
                    }
                    out.println("</ul>");
                }
                out.println("<p><a href='" + req.getContextPath() + "/index.jsp'>Volver</a></p>");
                out.println("</body></html>");
            }
        } catch (Exception e) {
            resp.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = resp.getWriter()) {
                out.println("<script>alert('Ha ocurrido un error inesperado'); window.location='" + req.getContextPath() + "/index.jsp';</script>");
            }
        }
    }

    private String escapeHtml(String s) {
        return s == null ? "" : s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;");
    }
}