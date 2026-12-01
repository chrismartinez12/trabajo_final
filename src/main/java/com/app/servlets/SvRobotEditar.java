
package com.app.servlets;

import com.app.logica.ControladoraLogica;
import com.app.logica.Robot;
import com.app.logica.Equipo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/SvRobotEditar")
public class SvRobotEditar extends HttpServlet {

    ControladoraLogica control = new ControladoraLogica();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idTexto = request.getParameter("id");

        try {
            int id = Integer.parseInt(idTexto);

            Robot robot = control.buscarUnRobot(id);

            if (robot == null) {
                response.sendRedirect(request.getContextPath() + "/SvRobotListar?error=Robot+no+encontrado");
                return;
            }

            request.setAttribute("robot", robot);
            request.setAttribute("equipos", control.listarEquipo());

            request.getRequestDispatcher("/WEB-INF/vistas/editarRobot.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/SvRobotListar?error=ID+invalido");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            Robot robot = control.buscarUnRobot(id);

            if (robot == null) {
                response.sendRedirect(request.getContextPath() + "/SvRobotListar?error=Robot+no+encontrado");
                return;
            }

            robot.setNombre(request.getParameter("nombre"));
            robot.setCreador(request.getParameter("creador"));
            robot.setFuncion(request.getParameter("funcion"));
            robot.setCategoria(request.getParameter("categoria"));

            robot.setPuntaje(Integer.parseInt(request.getParameter("puntaje")));
            robot.setEstado(request.getParameter("estado"));

            String equipoId = request.getParameter("equipoId");

            if (equipoId == null || equipoId.isEmpty()) {
                robot.setEquipo(null);
            } else {
                int idEquipo = Integer.parseInt(equipoId);
                Equipo equipo = control.buscarUnEquipo(idEquipo);

                if (equipo == null) {
                    throw new Exception("El equipo seleccionado no existe.");
                }

                robot.setEquipo(equipo);
            }

            control.editarRobot(robot);

            response.sendRedirect(request.getContextPath() + "/SvRobotListar");

        } catch (Exception e) {
            String error = URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8);
            response.sendRedirect(request.getContextPath() + "/SvRobotListar?error=" + error);
        }
    }
}
