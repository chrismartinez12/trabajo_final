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
public class Robot implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;

	@Basic
	private String nombre;
	private String Creador;
	private String funcion;
	private String categoria;
	private int puntaje;
	private String estado;

	@ManyToOne
	@JoinColumn(name = "equipo_id", nullable = true)
	private Equipo equipo;
	    
	public Robot() {
	}

	public Robot(String nombre, String creador, String funcion, String categoria, int puntaje,
			String estado) {
		super();
		this.nombre = nombre;
		this.Creador = creador;
		this.funcion = funcion;
		this.categoria = categoria;
		this.puntaje = puntaje;
		this.estado = estado;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCreador() {
		return Creador;
	}

	public void setCreador(String creador) {
		this.Creador = creador;
	}

	public String getFuncion() {
		return funcion;
	}

	public void setFuncion(String funcion) {
		this.funcion = funcion;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public int getPuntaje() {
		return puntaje;
	}

	public void setPuntaje(int puntaje) {
		this.puntaje = puntaje;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}
	public int getId() { return id; }
    
	public Equipo getEquipo() {
	    return equipo;
	}

	public void setEquipo(Equipo equipo) {
	    this.equipo = equipo;
	}

	@Override
	public String toString() {
		return "Robot [id=" + id + ", nombre=" + nombre + ", Creador=" + Creador + ", funcion=" + funcion
				+ ", categoria=" + categoria + ", puntaje=" + puntaje + ", estado=" + estado + ", equipo=" + equipo
				+ "]";
	}
   
}