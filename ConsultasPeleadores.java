package Package.model;

import jakarta.persistence.*;
import java.util.List;

public class ConsultasPeleadores {

	private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("UnidadPeleadores");

	
	//1
    public static void camposSeleccionados() {
        EntityManager em = emf.createEntityManager();
        String jpql = "SELECT p.nombre, p.estilo FROM Peleador p";
        List<Object[]> resultados = em.createQuery(jpql, Object[].class).getResultList();
        
        System.out.println("--- Nombres y Estilos ---");
        for (Object[] fila : resultados) {
            System.out.println("Nombre: " + fila[0] + ", Estilo: " + fila[1]);
        }
        em.close();
    }

    
    //2
    public static void listarPorEstilo(String estilo) {
        EntityManager em = emf.createEntityManager();
        
        // JPQL: Filtramos por el atributo "estilo" de la clase Peleador
        String jpql = "SELECT p FROM Peleador p WHERE p.estilo = :estilo";
        
        TypedQuery<Peleador> query = em.createQuery(jpql, Peleador.class);
        query.setParameter("estilo", estilo); 
        
        List<Peleador> resultados = query.getResultList();
        
        System.out.println("Resultados para el estilo: " + estilo);
        resultados.forEach(System.out::println);
        
        em.close();
    }
    
    
    //3
    public static void listarPeleadoresOrdenados() {
        EntityManager em = emf.createEntityManager();
        
        //Ordenamos por el atributo nombre de forma ascendente
        String jpql = "SELECT p FROM Peleador p ORDER BY p.nombre ASC";
        
        List<Peleador> resultados = em.createQuery(jpql, Peleador.class).getResultList();
        
        System.out.println("Peleadores ordenados por nombre (A-Z):");
        for (Peleador p : resultados) {
            System.out.println("- " + p.getNombre());
        }
        
        em.close();
    }
    
    
    
    //4 para busqueda exacta y aproximada aveces (LIKE)
    public static void busquedaAproximada(String patron) {
        EntityManager em = emf.createEntityManager();
        
        String jpql = "SELECT p FROM Peleador p WHERE p.nombre LIKE :patron";
        
        List<Peleador> resultados = em.createQuery(jpql, Peleador.class)
                                      .setParameter("patron", "%" + patron + "%")
                                      .getResultList();
        
        System.out.println("--- Coincidencias con: " + patron + " ---");
        resultados.forEach(System.out::println);
        em.close();
    }
    
    
    
    

    //5 para lo de las victorias de que un peleador tenga de minimo tantas y maximo tantas
    public static void rangoVictorias(Integer min, Integer max) {
        EntityManager em = emf.createEntityManager();
        String jpql = "SELECT s FROM Estadistica s WHERE s.victorias BETWEEN :min AND :max";
        List<Estadistica> resultados = em.createQuery(jpql, Estadistica.class)
                                         .setParameter("min", min)
                                         .setParameter("max", max)
                                         .getResultList();
        
        System.out.println("--- Estadísticas con victorias entre " + min + " y " + max + " ---");
        resultados.forEach(System.out::println);
        em.close();
    }

    
    
    
    // 6. Agregación: Sumas, Medias y Conteo
    public static void estadisticasGlobales() {
        EntityManager em = emf.createEntityManager();
        String jpql = "SELECT COUNT(p), AVG(s.victorias), SUM(s.victorias) " +
                      "FROM Peleador p JOIN p.estadisticas s";
        
        Object[] resumen = em.createQuery(jpql, Object[].class).getSingleResult();
        
        System.out.println("--- Resumen Global ---");
        System.out.println("Total Peleadores con estadisticas: " + resumen[0]);
        System.out.println("Media de victorias: " + resumen[1]);
        System.out.println("Suma total de victorias: " + resumen[2]);
        em.close();
    }

    
    
    //7 Join
    public static void listarPeleadoresYEventos() {
        EntityManager em = emf.createEntityManager();
     
        String jpql = "SELECT p FROM Peleador p JOIN p.eventos e WHERE e.nombre = :nombreEvento";
        List<Peleador> resultados = em.createQuery(jpql, Peleador.class)
                                      .setParameter("nombreEvento", "UFC 300")
                                      .getResultList();
        
        System.out.println("--- Peleadores en UFC 300 ---");
        resultados.forEach(p -> System.out.println(p.getNombre()));
        em.close();
    }
	
}
