package com.app.persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

import com.app.logica.Equipo;
import com.app.logica.Robot;

public class EquipoJpaController {
		
		// "Fábrica" de conexiones con la base de datos.
		// Nos permite crear EntityManager, que son los que realmente hacen el trabajo.
		private EntityManagerFactory emf = null;

		// En el constructor indicamos qué unidad de persistencia usar.
		// El nombre "ejemplojpa" debe coincidir con el que está en persistence.xml.
		public EquipoJpaController() {
			emf = Persistence.createEntityManagerFactory("ejemplojpa");
		}

		// Método que devuelve un nuevo EntityManager (una conexión lista para trabajar).
		// Podés pensarlo como: "dame un empleado que se conecte a la BD".
		public EntityManager getEntityManager() {
			return emf.createEntityManager();
		}

		// Método para crear (persistir) una Canción en la base de datos.
		public void crear(Equipo equi) {
			EntityManager em = null;
			try {
				// Abrimos la conexión (traemos al empleado).
				em = getEntityManager();
				
				// Iniciamos la transacción (arranca la promesa de que se hará todo o nada).
				em.getTransaction().begin();
				
				// Guardamos el objeto Cancion en la base (todavía no confirmado).
				em.persist(equi);
				
				// Confirmamos la transacción: ahora sí, el dato queda guardado en la BD.
				em.getTransaction().commit();
				
			} finally {
				// Cerramos la conexión si estaba abierta (el empleado termina su turno).
				if (em != null) {
					em.close();
			}
		}}
			// BUSCAR UNO: busca un Robot por su id.
						// No hace falta transacción porque no modifica nada en la base.
						public Equipo buscarUno(int id) {
						EntityManager em = getEntityManager();
						try {
						// find busca por clave primaria. Si no existe, devuelve null.
						return em.find(Equipo.class, id);
						} finally {
						em.close();
						}
						}
						// BUSCAR TODOS: devuelve una lista con todos los artistas.
						public List<Equipo> buscarTodos() {
						EntityManager em = getEntityManager();
						try {
						// Consulta JPQL: "traeme todos los objetos Artista"
						return em.createQuery("SELECT a FROM Equipo a", Equipo.class)
						.getResultList();
						} finally {
						em.close();
						}
						}

						// EDITAR: modifica un equipo existente.
						public void editar(Equipo equi) {
						    EntityManager em = getEntityManager();

						    try {
						        em.getTransaction().begin();

						        em.merge(equi);

						        em.getTransaction().commit();

						    } finally {
						        em.close();
						    }
						}

						// ELIMINAR: elimina un equipo por su ID.
						public void eliminar(int id) {
						    EntityManager em = getEntityManager();

						    try {
						        em.getTransaction().begin();

						        Equipo equi = em.find(Equipo.class, id);

						        if (equi != null) {
						            em.remove(equi);
						        }

						        em.getTransaction().commit();

						    } finally {
						        em.close();
						    }
						}
						//buscar nombre de equipo 
						 public List<Equipo> buscarPorNombreEquipo(String nombre) {
						        EntityManager em = getEntityManager();

						        try {
						            return em.createQuery(
						                "SELECT e FROM Equipo e WHERE LOWER(e.nombre) LIKE LOWER(:nombre)",
						                Equipo.class
						            )
						            .setParameter("nombre", "%" + nombre + "%")
						            .getResultList();

						        } finally {
						            em.close();
						        }
						    }

		
		}
