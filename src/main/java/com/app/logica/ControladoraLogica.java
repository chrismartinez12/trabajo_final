
package com.app.logica;

import java.util.List;

import com.app.persistencia.ControladoraPersistencia;

public class ControladoraLogica {

	// La controladora de persistencia se encarga de hablar con la BD.
	// Desde aquí la usamos como "puente" para guardar datos.
	ControladoraPersistencia controlPersis = new ControladoraPersistencia();

	// ----- ROBOT -----

	// Método de la capa lógica para crear un robot.
	// Antes de guardarlo en la BD, se hacen validaciones.
	public void crearRobot(Robot rob) throws Exception {

		// Validación: el robot debe tener un nombre
		if (rob.getNombre() == null || rob.getNombre().isEmpty()) {
			throw new Exception("El robot debe tener un nombre.");
		}

		// Validación: el robot debe tener un creador
		if (rob.getCreador() == null || rob.getCreador().isEmpty()) {
			throw new Exception("El robot debe tener un creador.");
		}

		// Validación: la función no puede estar vacía
		if (rob.getFuncion() == null || rob.getFuncion().isEmpty()) {
			throw new Exception("El robot debe tener una función.");
		}

		// Validación: la categoría no puede estar vacía
		if (rob.getCategoria() == null || rob.getCategoria().isEmpty()) {
			throw new Exception("El robot debe tener una categoría.");
		}

		// Validación: el puntaje debe ser positivo
		if (rob.getPuntaje() <= 0) {
			throw new Exception("El puntaje del robot debe ser mayor a 0.");
		}

		// Validación: el estado no puede estar vacío
		if (rob.getEstado() == null || rob.getEstado().isEmpty()) {
			throw new Exception("El robot debe tener un estado.");
		}
        //validacin: para que solo halla un equipo por robot
		if (rob.getEquipo() != null) {
			Long cantidad = controlPersis.contarRobotsPorEquipo(rob.getEquipo().getId());

			if (cantidad > 0) {
				throw new Exception("Este equipo ya tiene un robot asignado.");
			}
		}

		// Si pasa todas las validaciones, se guarda en la base de datos
		controlPersis.crearRobot(rob);
	}

	// BUSCAR UN ROBOT por su id
	public Robot buscarUnRobot(int id) {
		return controlPersis.buscarRobot(id);
	}

	// LISTAR TODOS LOS ROBOTS
	public List<Robot> listarRobot() {
		return controlPersis.buscarTodosLosRobot();
	}

	// RANKING
	public List<Robot> listarRobotsPorPuntaje() {
		return controlPersis.listarRobotsPorPuntaje();
	}

	// BUSCAR ROBOTS POR NOMBRE
	public List<Robot> buscarRobotsPorNombre(String nombre) {
		if (nombre == null || nombre.trim().isEmpty()) {
			return listarRobot();
		}

		return controlPersis.buscarRobotsPorNombre(nombre.trim());
	}

	// EDITAR ROBOT
	public void editarRobot(Robot rob) throws Exception {

		Robot existente = controlPersis.buscarRobot(rob.getId());

		if (existente == null) {
			throw new Exception("No existe un robot con ese ID.");
		}

		if (rob.getNombre() == null || rob.getNombre().trim().isEmpty()) {
			throw new Exception("El robot debe tener un nombre.");
		}

		if (rob.getCreador() == null || rob.getCreador().trim().isEmpty()) {
			throw new Exception("El robot debe tener un creador.");
		}

		if (rob.getFuncion() == null || rob.getFuncion().trim().isEmpty()) {
			throw new Exception("El robot debe tener una función.");
		}

		if (rob.getCategoria() == null || rob.getCategoria().trim().isEmpty()) {
			throw new Exception("El robot debe tener una categoría.");
		}

		if (rob.getEstado() == null || rob.getEstado().trim().isEmpty()) {
			throw new Exception("El robot debe tener un estado.");
		}
		
		if (rob.getEquipo() != null) {

		    List<Robot> robots = controlPersis.buscarTodosLosRobot();

		    for (Robot otro : robots) {

		        if (otro.getId() != rob.getId()
		                && otro.getEquipo() != null
		                && otro.getEquipo().getId() == rob.getEquipo().getId()) {

		            throw new Exception("Este equipo ya tiene otro robot asignado.");
		        }
		    }
		}

		controlPersis.editarRobot(rob);
	}

	// ELIMINAR ROBOT
	public void eliminarRobot(int id) throws Exception {

		if (controlPersis.buscarRobot(id) == null) {
			throw new Exception("No existe un robot con ese ID.");
		}

		controlPersis.eliminarRobot(id);
	}

	// ----- EQUIPO -----

	// Método de la capa lógica para crear un equipo.
	// Se valida que tenga datos coherentes antes de persistirlo.
	public void crearEquipo(Equipo equi) throws Exception {

		// Validación: el nombre no puede estar vacío
		if (equi.getNombre() == null || equi.getNombre().isEmpty()) {
			throw new Exception("El equipo debe tener un nombre.");
		}

		// Validación: la institución no puede estar vacía
		if (equi.getInstitucion() == null || equi.getInstitucion().isEmpty()) {
			throw new Exception("El equipo debe tener una institución.");
		}

		// Validación: el profesor no puede estar vacío
		if (equi.getProfesor() == null || equi.getProfesor().isEmpty()) {
			throw new Exception("El equipo debe tener un profesor.");
		}

		// Validación: debe tener al menos un integrante
		if (equi.getIntegrantes() <= 0) {
			throw new Exception("El equipo debe tener al menos un integrante.");
		}

		// Validación: el país no puede estar vacío
		if (equi.getPais() == null || equi.getPais().isEmpty()) {
			throw new Exception("El equipo debe tener un país.");
		}

		// Si pasa todas las validaciones, se guarda en la base de datos
		controlPersis.crearEquipo(equi);
	}

	// BUSCAR UN EQUIPO por su id
	public Equipo buscarUnEquipo(int id) {
		return controlPersis.buscarEquipo(id);
	}

	// LISTAR TODOS LOS EQUIPOS
	public List<Equipo> listarEquipo() {
		return controlPersis.buscarTodosLosEquipo();
	}

	// EDITAR EQUIPO
	public void editarEquipo(Equipo equi) throws Exception {

		Equipo existente = controlPersis.buscarEquipo(equi.getId());

		if (existente == null) {
			throw new Exception("No existe un equipo con ese ID.");
		}

		if (equi.getNombre() == null || equi.getNombre().trim().isEmpty()) {
			throw new Exception("El equipo debe tener un nombre.");
		}

		if (equi.getInstitucion() == null || equi.getInstitucion().trim().isEmpty()) {
			throw new Exception("El equipo debe tener una institución.");
		}

		if (equi.getProfesor() == null || equi.getProfesor().trim().isEmpty()) {
			throw new Exception("El equipo debe tener un profesor.");
		}

		if (equi.getIntegrantes() <= 0) {
			throw new Exception("El equipo debe tener al menos un integrante.");
		}

		if (equi.getPais() == null || equi.getPais().trim().isEmpty()) {
			throw new Exception("El equipo debe tener un país.");
		}

		controlPersis.editarEquipo(equi);
	}

	// ELIMINAR EQUIPO
	public void eliminarEquipo(int id) throws Exception {

		if (controlPersis.buscarEquipo(id) == null) {
			throw new Exception("No existe un equipo con ese ID.");
		}

		if (controlPersis.contarRobotsPorEquipo(id) > 0) {
			throw new Exception("No se puede eliminar el equipo porque tiene robots asociados.");
		}

		controlPersis.eliminarEquipo(id);
	}

	// BUSCAR EQUIPO POR NOMBRE
	public List<Equipo> buscarEquipoPorNombre(String nombre) {
		if (nombre == null || nombre.trim().isEmpty()) {
			return listarEquipo();
		}

		return controlPersis.buscarEquipoPorNombre(nombre.trim());
	}

}
