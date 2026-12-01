package com.app.persistencia;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

import com.app.logica.Robot;

public class RobotJpaController {
		
		// "Fábrica" de conexiones (EntityManagerFactory).
		// Sirve para crear EntityManager, que son los que realmente hablan con la BD.
		private EntityManagerFactory emf = null;

		// En el constructor decimos con qué unidad de persistencia vamos a trabajar.
		// Esa unidad está definida en persistence.xml con el nombre "ejemplojpa".
		public RobotJpaController() {
			emf = Persistence.createEntityManagerFactory("ejemplojpa");
		}

		// Método que crea y devuelve un nuevo "EntityManager".
		// Pensalo como: "dame un empleado que se conecte a la base para trabajar".
		public EntityManager getEntityManager() {
			return emf.createEntityManager();
		}

		// Método para guardar un Artista en la base de datos.
		public void crear(Robot Rob) {
			EntityManager em = null;
			try {
				// Abrimos la conexión (pedimos un empleado).
				em = getEntityManager();
				
				// Iniciamos una transacción: empieza la "promesa".
				em.getTransaction().begin();
				
				// Guardamos el objeto en la base (pero todavía no está confirmado).
				em.persist(Rob);
				
				// Confirmamos la transacción: ahora sí el objeto queda guardado.
				em.getTransaction().commit();
			} finally {
				// Cerramos la conexión (el empleado ya no hace falta).
				if (em != null) {
					em.close();
				}
			}
			}
			// BUSCAR UNO: busca un Robot por su id.
			// No hace falta transacción porque no modifica nada en la base.
			public Robot buscarUno(int id) {
			EntityManager em = getEntityManager();
			try {
			// find busca por clave primaria. Si no existe, devuelve null.
			return em.find(Robot.class, id);
			} finally {
			em.close();
			}
			}
			// BUSCAR TODOS: devuelve una lista con todos los artistas.
			public List<Robot> buscarTodos() {
			EntityManager em = getEntityManager();
			try {
			// Consulta JPQL: "traeme todos los objetos Artista"
			return em.createQuery("SELECT a FROM Robot a", Robot.class)
			.getResultList();
			} finally {
			em.close();
			}
			
		}
			// EDITAR: modifica un robot existente.
			public void editar(Robot rob) {
			    EntityManager em = getEntityManager();

			    try {
			        em.getTransaction().begin();

			        em.merge(rob);

			        em.getTransaction().commit();

			    } finally {
			        em.close();
			    }
			}

			// ELIMINAR: elimina un robot por su ID.
			public void eliminar(int id) {
			    EntityManager em = getEntityManager();

			    try {
			        em.getTransaction().begin();

			        Robot rob = em.find(Robot.class, id);

			        if (rob != null) {
			            em.remove(rob);
			        }

			        em.getTransaction().commit();

			    } finally {
			        em.close();
			    }
			}
			
			// ----- BUSCAR POR NOMBRE -----

		    public List<Robot> buscarPorNombre(String nombre) {
		        EntityManager em = getEntityManager();

		        try {
		            return em.createQuery(
		                "SELECT r FROM Robot r WHERE LOWER(r.nombre) LIKE LOWER(:nombre)",
		                Robot.class
		            )
		            .setParameter("nombre", "%" + nombre + "%")
		            .getResultList();

		        } finally {
		            em.close();
		        }
		    }
		    
		    // ----- RANKING POR PUNTAJE -----

		    public List<Robot> listarPorPuntaje() {
		        EntityManager em = getEntityManager();

		        try {
		            return em.createQuery(
		                "SELECT r FROM Robot r ORDER BY r.puntaje DESC",
		                Robot.class
		            ).getResultList();

		        } finally {
		            em.close();
		        }
		    }
		    
		    public Long contarRobotsPorEquipo(int idEquipo) {

		        EntityManager em = getEntityManager();

		        try {
		            return em.createQuery(
		                "SELECT COUNT(r) FROM Robot r WHERE r.equipo.id = :id",
		                Long.class
		            )
		            .setParameter("id", idEquipo)
		            .getSingleResult();

		        } finally {
		            em.close();
		        }
		    }
		    
		    
			
	}

