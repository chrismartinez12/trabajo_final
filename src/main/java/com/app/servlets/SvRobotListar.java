
package com.app.servlets;

import com.app.logica.ControladoraLogica;
import com.app.logica.Robot;
import com.app.logica.Equipo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/SvRobotListar")
public class SvRobotListar extends HttpServlet {

    ControladoraLogica control = new ControladoraLogica();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Robot> robots = control.listarRobotsPorPuntaje();
        List<Equipo> equipos = control.listarEquipo();

        request.setAttribute("robots", robots);
        request.setAttribute("todosLosRobots", robots);
        request.setAttribute("equipos", equipos);

        request.getRequestDispatcher("/WEB-INF/vistas/Robots.jsp")
                .forward(request, response);
    }
}
