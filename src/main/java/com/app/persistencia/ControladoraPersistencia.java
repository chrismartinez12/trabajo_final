package com.app.persistencia;

import com.app.logica.Robot;

import java.util.List;

import com.app.logica.Equipo;

public class ControladoraPersistencia {
	// Robot: Creamos una instancia del controlador que sabe cómo hablar con la
		// base de datos
		RobotJpaController RobotJpa = new RobotJpaController();

		// Equipo: Creamos una instancia del controlador que sabe cómo hablar con la
		// base de datos
		
		EquipoJpaController EquipoJpa = new EquipoJpaController();

		// Este método es el que se usa desde otras capas para crear un ROBOT
		public void crearRobot(Robot Robot) {
			// Delegamos la tarea al controlador especializado
			RobotJpa.crear(Robot);
		}
		
		public void crearEquipo(Equipo Equipo) {
			// Delegamos la tarea al controlador especializado
			EquipoJpa.crear(Equipo);
		}
		
		// BUSCAR UN Robot
		public Robot buscarRobot(int id) {
		return RobotJpa.buscarUno(id);
		}
		// BUSCAR TODOS LOS Robot
		public List<Robot> buscarTodosLosRobot() {
		return RobotJpa.buscarTodos();
		}
		// BUSCAR UN Equipo
		public Equipo buscarEquipo(int id) {
		return EquipoJpa.buscarUno(id);
		}
		
		public List<Equipo> buscarTodosLosEquipo() {
		return EquipoJpa.buscarTodos();
		}

		// EDITAR ROBOT
		public void editarRobot(Robot robot) {
		    RobotJpa.editar(robot);
		}

		// ELIMINAR ROBOT
		public void eliminarRobot(int id) {
		    RobotJpa.eliminar(id);
		}

		// EDITAR EQUIPO
		public void editarEquipo(Equipo equipo) {
		    EquipoJpa.editar(equipo);
		}

		// ELIMINAR EQUIPO
		public void eliminarEquipo(int id) {
		    EquipoJpa.eliminar(id);
		} 

	    // ----- RANKING DE ROBOTS -----

	    public List<Robot> listarRobotsPorPuntaje() {
	        return RobotJpa.listarPorPuntaje();
	    }

	    // ----- BUSCAR ROBOTS POR NOMBRE -----

	    public List<Robot> buscarRobotsPorNombre(String nombre) {
	        return RobotJpa.buscarPorNombre(nombre);
	    }
	    
	 // CONTAR ROBOTS DE UN EQUIPO
	    public Long contarRobotsPorEquipo(int idEquipo) {
	        return RobotJpa.contarRobotsPorEquipo(idEquipo);
	    }
	    // buscar equipo por nombre
	    public List<Equipo> buscarEquipoPorNombre(String nombre) {
	        return EquipoJpa.buscarPorNombreEquipo(nombre);
	    }


		
}
