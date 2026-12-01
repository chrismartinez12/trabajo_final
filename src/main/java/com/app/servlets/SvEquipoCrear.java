
package com.app.servlets;

import com.app.logica.ControladoraLogica;
import com.app.logica.Equipo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/SvEquipoCrear")
public class SvEquipoCrear extends HttpServlet {

    ControladoraLogica control = new ControladoraLogica();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String nombre = request.getParameter("nombre");
            String institucion = request.getParameter("institucion");
            String Profesor = request.getParameter("profesor");
            int integrantes = Integer.parseInt(request.getParameter("integrantes"));
            String pais = request.getParameter("pais");

            Equipo equipo = new Equipo();

            equipo.setNombre(nombre);
            equipo.setInstitucion(institucion);
            equipo.setProfesor(Profesor);
            equipo.setIntegrantes(integrantes);
            equipo.setPais(pais);
            control.crearEquipo(equipo);

            response.sendRedirect(request.getContextPath() + "/SvEquipoListar");

        } catch (Exception e) {
            throw new ServletException("Error al crear el equipo: " + e.getMessage(), e);
        }
    }
}
