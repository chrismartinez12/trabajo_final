
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, com.app.logica.Robot, com.app.logica.Equipo" %>

<%
    List<Robot> robots = (List<Robot>) request.getAttribute("robots");
    List<Equipo> equipos = (List<Equipo>) request.getAttribute("equipos");
    List<Robot> todosLosRobots = (List<Robot>) request.getAttribute("todosLosRobots");

    String error = (String) request.getAttribute("error");

    if (error == null) {
        error = request.getParameter("error");
    }
%>

<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">
    <title>Robots - Torneo de Robótica</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/formulario.css">
</head>

<body>

<header>
    <h1>Torneo de Robótica</h1>

    <nav>
        <a href="<%= request.getContextPath() %>/index.html">Inicio</a>
        <a href="<%= request.getContextPath() %>/SvRobotListar">Robots</a>
        <a href="<%= request.getContextPath() %>/SvEquipoListar">Equipos</a>
    </nav>
</header>

<main>

    <h2>Listado de Robots</h2>

    <% if (error != null) { %>
        <p class="error"><%= error %></p>
    <% } %>

    <form action="<%= request.getContextPath() %>/SvRobotBuscar" method="GET">
        <input type="text" name="nombre" placeholder="Buscar robot por nombre">
        <button type="submit">Buscar</button>
        <a href="<%= request.getContextPath() %>/SvRobotListar">Mostrar todos</a>
    </form>

    <h3>Robots registrados</h3>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Puesto</th>
                <th>Nombre</th>
                <th>Creador</th>
                <th>Función</th>
                <th>Categoría</th>
                <th>Puntaje</th>
                <th>Estado</th>
                <th>Equipo</th>
                <th>Acciones</th>
            </tr>
        </thead>

        <tbody>

            <% if (robots != null && !robots.isEmpty()) { %>

                <% for (Robot r : robots) {

                    int puesto = 1;

                    if (todosLosRobots != null) {
                        for (Robot otro : todosLosRobots) {
                            if (otro.getPuntaje() > r.getPuntaje()) {
                                puesto++;
                            }
                        }
                    }
                %>

                <tr>
                    <td><%= r.getId() %></td>
                    <td><%= puesto %></td>
                    <td><%= r.getNombre() %></td>
                    <td><%= r.getCreador() %></td>
                    <td><%= r.getFuncion() %></td>
                    <td><%= r.getCategoria() %></td>
                    <td><%= r.getPuntaje() %></td>
                    <td><%= r.getEstado() %></td>

                    <td>
                        <%= r.getEquipo() != null ? r.getEquipo().getNombre() : "Sin equipo" %>
                    </td>

                    <td class="acciones">

                        <a href="<%= request.getContextPath() %>/SvRobotEditar?id=<%= r.getId() %>">
                            Editar
                        </a>

                        <form action="<%= request.getContextPath() %>/SvRobotEliminar" method="POST">
                            <input type="hidden" name="id" value="<%= r.getId() %>">

                            <button type="submit" class="peligro"
                                onclick="return confirm('¿Eliminar este robot?')">
                                Eliminar
                            </button>
                        </form>

                    </td>
                </tr>

                <% } %>

            <% } else { %>

                <tr>
                    <td colspan="10" class="vacio">No hay robots registrados.</td>
                </tr>

            <% } %>

        </tbody>
    </table>

    <section>

        <h2>Registrar nuevo robot</h2>

        <form action="<%= request.getContextPath() %>/SvRobotCrear"
              method="POST" class="formulario">

            <div>
            <label for="nombre">Nombre:</label>
            <input type="text" id="nombre" name="nombre" required>
            </div>
            
            <div>
            <label>Creador:</label>
            <input type="text" name="creador" required>
            </div>
            
            <div>
            <label>Función:</label>
            <input type="text" name="funcion" required>
            </div>
            
            <div>
            <label>Categoría:</label>
            <input type="text" name="categoria" required>
            </div>
            
            <div>
            <label>Puntaje:</label>
            <input type="number" name="puntaje" min="1" required>
            </div>
            
            <div>
            <label>Estado:</label>
            <input type="text" name="estado" required>
            </div>
            
            <div>
            <label>Equipo:</label>

            <select name="equipoId">
                <option value="">Sin equipo</option>

                <% if (equipos != null) {
                    for (Equipo e : equipos) { %>

                        <option value="<%= e.getId() %>">
                            <%= e.getNombre() %>
                        </option>

                <%  }
                   } %>

            </select>
            </div>

            <button type="submit">Registrar robot</button>

        </form>

    </section>

</main>

<footer>
    <p>Christopher Martinez y Leonel Villarrubia — Instituto Técnico Ntra. Sra. de Fátima (A-893)</p>
</footer>

</body>
</html>
