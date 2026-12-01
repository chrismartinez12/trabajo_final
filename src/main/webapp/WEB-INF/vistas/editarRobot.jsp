
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page
	import="java.util.List, com.app.logica.Robot, com.app.logica.Equipo"%>

<%
Robot r = (Robot) request.getAttribute("robot");
List<Equipo> equipos = (List<Equipo>) request.getAttribute("equipos");
%>

<!DOCTYPE html>
<html lang="es">

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Editar robot</title>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/formulario.css">
</head>

<body>

	<header>
		<h1>Torneo de Robótica</h1>

		<nav>
			<a href="<%=request.getContextPath()%>/index.html">Inicio</a> <a
				href="<%=request.getContextPath()%>/SvRobotListar">Robots</a> <a
				href="<%=request.getContextPath()%>/SvEquipoListar">Equipos</a>
		</nav>
	</header>

	<main>

		<h2>Editar robot</h2>

		<%
		if (r == null) {
		%>

		<div class="error">No se recibió ningún robot para editar.</div>

		<a class="boton secundario"
			href="<%=request.getContextPath()%>/SvRobotListar"> Volver </a>

		<%
		} else {
		%>

		<form class="formulario"
			action="<%=request.getContextPath()%>/SvRobotEditar" method="post">

			<input type="hidden" name="id" value="<%=r.getId()%>"> <label>
				Nombre <input type="text" name="nombre" value="<%=r.getNombre()%>"
				required>
			</label> <label> Creador <input type="text" name="creador"
				value="<%=r.getCreador()%>" required>
			</label> <label> Función <input type="text" name="funcion"
				value="<%=r.getFuncion()%>" required>
			</label> <label> Categoría <input type="text" name="categoria"
				value="<%=r.getCategoria()%>" required>
			</label> <label> Puntaje <input type="number" name="puntaje" min="0"
				value="<%=r.getPuntaje()%>" required>
			</label> <label> Estado <input type="text" name="estado"
				value="<%=r.getEstado()%>" required>
			</label> <label> Equipo <select name="equipoId">

					<option value="" <%=r.getEquipo() == null ? "selected" : ""%>>
						Sin equipo</option>

					<%
					if (equipos != null) {
						for (Equipo e : equipos) {
					%>

					<option value="<%=e.getId()%>"
						<%=r.getEquipo() != null && r.getEquipo().getId() == e.getId() ? "selected" : ""%>>

						<%=e.getNombre()%>

					</option>

					<%
					}
					}
					%>

			</select>
			</label>

			<div>
				<button type="submit">Guardar cambios</button>

				<a class="boton secundario"
					href="<%=request.getContextPath()%>/SvRobotListar"> Cancelar
				</a>
			</div>

		</form>

		<%
		}
		%>

	</main>

	<footer>
		<p>Christopher Martinez y Leonel Villarrubia — Instituto Técnico
			Ntra. Sra. de Fátima (A-893)</p>
	</footer>

</body>
</html>
