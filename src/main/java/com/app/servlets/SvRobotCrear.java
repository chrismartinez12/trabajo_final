
package com.app.servlets;

import com.app.logica.ControladoraLogica;
import com.app.logica.Equipo;
import com.app.logica.Robot;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/SvRobotCrear")
public class SvRobotCrear extends HttpServlet {

    ControladoraLogica control = new ControladoraLogica();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String nombre = request.getParameter("nombre");
            String creador = request.getParameter("creador");
            String funcion = request.getParameter("funcion");
            String categoria = request.getParameter("categoria");
          
            int Puntaje = Integer.parseInt(request.getParameter("puntaje"));
            String estado = request.getParameter("estado");

            Robot robot = new Robot();

            robot.setNombre(nombre);
            robot.setCreador(creador);
            robot.setFuncion(funcion);
            robot.setCategoria(categoria);
            
            robot.setPuntaje(Puntaje);
            robot.setEstado(estado);
            
            // BUSCAR Y ASIGNAR EQUIPO
            String equipoId = request.getParameter("equipoId");

            if (equipoId != null && !equipoId.trim().isEmpty()) {

                Equipo equipo = control.buscarUnEquipo(
                    Integer.parseInt(equipoId)
                );

                if (equipo == null) {
                    throw new Exception("El equipo seleccionado no existe.");
                }

                robot.setEquipo(equipo);
            }


            try {
                control.crearRobot(robot);

                response.sendRedirect(request.getContextPath() + "/SvRobotListar");

            } catch (Exception e) {

                request.setAttribute("error", e.getMessage());

                request.setAttribute("robots", control.listarRobotsPorPuntaje());
                request.setAttribute("todosLosRobots", control.listarRobotsPorPuntaje());
                request.setAttribute("equipos", control.listarEquipo());

                request.getRequestDispatcher("/WEB-INF/vistas/Robots.jsp")
                       .forward(request, response);
            }

        } catch (Exception e) {
            throw new ServletException("Error al crear el robot: " + e.getMessage(), e);
        }
    }
}
