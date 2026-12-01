<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.app.logica.Equipo" %>

<%
    Equipo e = (Equipo) request.getAttribute("equipo");
%>

<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Editar equipo</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/formulario.css">
</head>
<body>

<header>
  <h1>Torneo de Robótica</h1>
  <nav>
    <a href="index">inicio</a>
    <a href="SvRobotListar">Robots</a>
    <a href="SvEquipoListar">Equipos</a>
  </nav>
</header>

<main>

  <h2>Editar equipo</h2>

  <% if (e == null) { %>
    <div class="error">No se recibió ningún equipo para editar.</div>
    <a class="boton secundario" href="SvEquipoListar">Volver</a>

  <% } else { %>

  <form class="formulario" action="SvEquipoEditar" method="post">

    <input type="hidden" name="id" value="<%= e.getId() %>">

    <label>Nombre
      <input type="text" name="nombre" value="<%= e.getNombre() %>" required>
    </label>

    <label>Institución
      <input type="text" name="institucion" value="<%= e.getInstitucion() %>" required>
    </label>

    <label>Profesor
      <input type="text" name="profesor" value="<%= e.getProfesor() %>" required>
    </label>

    <label>Integrantes
      <input type="number" name="integrantes" min="1" value="<%= e.getIntegrantes() %>" required>
    </label>

    <label>País
      <input type="text" name="pais" value="<%= e.getPais() %>" required>
    </label>


    <div>
      <button type="submit">Guardar cambios</button>
      <a class="boton secundario" href="SvEquipoListar">Cancelar</a>
    </div>

  </form>

  <% } %>

</main>

<footer>Prof. Sebastián Muñoz — Instituto Técnico Ntra. Sra. de Fátima (A-893)</footer>

</body>
</html>