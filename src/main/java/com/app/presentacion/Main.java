package com.app.presentacion;

import com.app.logica.Robot;
import com.app.logica.Equipo;

import java.util.List;

import com.app.logica.ControladoraLogica;

public class Main {
		public static void main(String[] args) {
		// INSTANCIAR DOS Robots
			Robot rob1 = new Robot("peque","chris","ayudar a las personas","ayuda",100,"perfecto");
			Robot rob2 = new Robot("MARK","carlos","ayuda 2.0","inventos feos",1000,"horrible");
			
			// INSTANCIAR DOS CANCIONES
			Equipo grupo1 = new Equipo("waternova","fatimanoes","bases",4,"Argentina");
			Equipo grupo2 = new Equipo("fec","Fatimasies","onairam",5,"anitnegrA");
			
			ControladoraLogica control = new ControladoraLogica();
			
			try {
				 // CREAR DOS ROBOTS
				control.crearRobot(rob1);
				control.crearRobot(rob2);

	            // CREAR DOS EQUIPOS
				control.crearEquipo(grupo1);
				control.crearEquipo(grupo2);
	            
			} catch (Exception e) {
				System.out.println("No se pudo crear el elemento: " + e.getMessage());
			}
			
			// ----- LECTURA DE Robots -----
			System.out.println("=== TODOS LOS Robots ===");
			
			List<Robot> Robots = control.listarRobot();
			for (Robot R : Robots) {
			System.out.println(R);
			}
			System.out.println("=== BUSCAR Robot CON ID 1 ===");
			Robot encontrado = control.buscarUnRobot(1);
			if (encontrado != null) {
			System.out.println(encontrado);
			} else {
			System.out.println("No existe ese Robot con ese id");
			}
			System.out.println("=== BUSCAR Robot CON ID 999 ===");
			Robot noExiste = control.buscarUnRobot(999);
			if (noExiste != null) {
			System.out.println(noExiste);
			} else {
			System.out.println("No existe ese Robot con ese id");
			}
			
			// ----- LECTURA DE Equipo -----
			System.out.println("=== TODOS LOS Equipos ===");
			List<Equipo> Equipos = control.listarEquipo();
			for (Equipo E : Equipos) {
			System.out.println(E);
			}
			System.out.println("=== BUSCAR Equipo CON ID 1 ===");
			Equipo encontrarEquipo = control.buscarUnEquipo(1);
			if (encontrarEquipo != null) {
			System.out.println(encontrarEquipo);
		    } else {
			System.out.println("No existe ese Equipo con ese id");
			}
			System.out.println("=== BUSCAR Equipo CON ID 999 ===");
			Robot noExisteEquipo = control.buscarUnRobot(999);
			if (noExisteEquipo != null) {
			System.out.println(noExisteEquipo);
			} else {
			System.out.println("No existe ese Equipo con ese id");
			}

		}
	}

