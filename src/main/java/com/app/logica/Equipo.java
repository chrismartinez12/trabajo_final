package com.app.logica;
import jakarta.persistence.Basic;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.io.Serializable;
@Entity
public class Equipo {
	    @Id
	    @GeneratedValue(strategy = GenerationType.AUTO)
	    private int id;
 
	    @Basic
	    private String nombre;
	    private String institucion;
	    private String Profesor;
	    private int integrantes;
	    private String pais;

	   
	    public Equipo() { 

	   }

		public Equipo(String nombre, String institucion, String profesor, int integrantes, String pais
				) {
			super();
			this.nombre = nombre;
			this.institucion = institucion;
			this.Profesor = profesor;
			this.integrantes = integrantes;
			this.pais = pais;
		}

		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}

		public String getInstitucion() {
			return institucion;
		}

		public void setInstitucion(String institucion) {
			this.institucion = institucion;
		}

		public String getProfesor() {
			return Profesor;
		}

		public void setProfesor(String profesor) {
			this.Profesor = profesor;
		}

		public int getIntegrantes() {
			return integrantes;
		}

		public void setIntegrantes(int integrantes) {
			this.integrantes = integrantes;
		}

		public String getPais() {
			return pais;
		}

		public void setPais(String pais) {
			this.pais = pais;
		}

		
		
		public int getId() { return id; }

		@Override
		public String toString() {
			return "Equipo [id=" + id + ", nombre=" + nombre + ", institucion=" + institucion + ", Profesor=" + Profesor
					+ ", integrantes=" + integrantes + ", pais=" + pais + "]";
		}
		
		

		
	    
}

