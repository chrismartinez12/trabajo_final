
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, com.app.logica.Equipo" %>

<%
    List<Equipo> equipos = (List<Equipo>) request.getAttribute("equipos");
    String error = request.getParameter("error");
%>

<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Equipos</title>
 <link rel="stylesheet" href="${pageContext.request.contextPath}/css/formulario.css">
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

  <% if (error != null) { %>
    <div class="error"><%= error %></div>
  <% } %>
  
  <h2>Equipo registrados</h2>
  
  <form action="<%= request.getContextPath() %>/SvEquipoBuscar" method="get">
    <input type="text" name="nombre" placeholder="Buscar equipo..." required>
    <button type="submit">Buscar</button>
</form>
  
     <a href="<%= request.getContextPath() %>/SvEquipoListar">
        Mostrar todos
    </a>

  <table>
    <tr>
      <th>ID</th>
      <th>Nombre</th>
      <th>Institución</th>
      <th>Profesor</th>
      <th>Integrantes</th>
      <th>País</th>
      <th>Acciones</th>
    </tr>

    <% if (equipos == null || equipos.isEmpty()) { %>
      <tr>
        <td colspan="9" class="vacio">Todavía no hay equipos cargados.</td>
      </tr>
    <% } else {
         for (Equipo e : equipos) { %>

      <tr>
        <td><%= e.getId() %></td>
        <td><%= e.getNombre() %></td>
        <td><%= e.getInstitucion() %></td>
        <td><%= e.getProfesor() %></td>
        <td><%= e.getIntegrantes() %></td>
        <td><%= e.getPais() %></td>

        <td class="acciones">
          <a class="boton" href="SvEquipoEditar?id=<%= e.getId() %>">Editar</a>

          <form action="SvEquipoEliminar" method="post" onsubmit="return confirm('¿Eliminar este equipo?');">
            <input type="hidden" name="id" value="<%= e.getId() %>">
            <button type="submit" class="peligro">Eliminar</button>
          </form>
        </td>
      </tr>

    <%   }
       } %>
  </table>

  <h2>Nuevo equipo</h2>

  <form class="formulario" action="SvEquipoCrear" method="post">

    <label>Nombre
      <input type="text" name="nombre" required>
    </label>

    <label>Institución
      <input type="text" name="institucion" required>
    </label>

    <label>Profesor
      <input type="text" name="profesor" required>
    </label>

    <label>Integrantes
      <input type="number" name="integrantes" min="1" required>
    </label>

    <label>País
      <input type="text" name="pais" required>
    </label>

    <button type="submit">Guardar</button>
    

  </form>

</main>

<footer>
<p>Christopher Martinez y Leonel Villarrubia — Instituto Técnico Ntra. Sra. de Fátima (A-893)</p>
</footer>

</body>
</html>