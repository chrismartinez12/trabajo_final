package com.app.servlets;

import com.app.logica.ControladoraLogica;
import com.app.logica.Equipo;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/SvEquipoEditar")
public class SvEquipoEditar extends HttpServlet {

    ControladoraLogica control = new ControladoraLogica();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Equipo equipo = control.buscarUnEquipo(id);

            if (equipo == null) {
                response.sendRedirect("SvEquipoListar?error=Equipo+no+encontrado");
                return;
            }

            request.setAttribute("equipo", equipo);
            request.getRequestDispatcher("/WEB-INF/vistas/editarEquipo.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            response.sendRedirect("SvEquipoListar?error=ID+invalido");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Equipo equipo = control.buscarUnEquipo(id);

            if (equipo == null) {
                response.sendRedirect("SvEquipoListar?error=Equipo+no+encontrado");
                return;
            }

            equipo.setNombre(request.getParameter("nombre"));
            equipo.setInstitucion(request.getParameter("institucion"));
            equipo.setProfesor(request.getParameter("profesor"));
            equipo.setIntegrantes(Integer.parseInt(request.getParameter("integrantes")));
            equipo.setPais(request.getParameter("pais"));

            control.editarEquipo(equipo);

            response.sendRedirect("SvEquipoListar");

        } catch (Exception e) {
            String error = URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8);
            response.sendRedirect("SvEquipoListar?error=" + error);
        }
    }
}