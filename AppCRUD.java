package Package.model;

import jakarta.persistence.*;
import java.util.List;

public class AppCRUD {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("UnidadPeleadores");

    public static void main(String[] args) {

    	
    	eliminarTodosPeleadores();
        eliminarTodosEventos();

        Evento evento1 = crearEvento("UFC 300");
        Evento evento2 = crearEvento("Boxeo Mania");
        Evento evento3 = crearEvento("UFC 229");
        Evento evento4 = crearEvento("Wrestlemania");
        Evento evento5 = crearEvento("UFC Fight Night");
        Evento evento6 = crearEvento("Bellator 300");
        Evento evento7 = crearEvento("ONE Championship");
        Evento evento8 = crearEvento("Glory Kickboxing");
        Evento evento9 = crearEvento("AEW Dynamite");
        Evento evento10 = crearEvento("UFC 280");
        

        Peleador p1 = crearPeleador("Conor McGregor", "MMA", 22, 6, evento1);
        Peleador p2 = crearPeleador("Tyson Fury", "Boxeo", 34, 0, evento2);
        Peleador p3 = crearPeleador("Khabib","MMA",29, 0,evento3);
        Peleador p4 = crearPeleador("Matt henry", "WWE", 8, 8, evento4);
        Peleador p5 = crearPeleador("Israel Adesanya", "MMA", 24, 3, evento5);
        Peleador p6 = crearPeleador("Jon Jones", "MMA", 27, 1, evento6);
        Peleador p7 = crearPeleador("Alexander Volkanovski", "MMA", 26, 3, evento10);
        Peleador p8 = crearPeleador("Charles Oliveira", "MMA", 34, 10, evento10);
        Peleador p9 = crearPeleador("Canelo Alvarez", "Boxeo", 60, 2, evento2);
        Peleador p10 = crearPeleador("Anthony Joshua", "Boxeo", 26, 3, evento2);
        Peleador p11 = crearPeleador("Rico Verhoeven", "Kickboxing", 64, 10, evento8);
        Peleador p12 = crearPeleador("Badr Hari", "Kickboxing", 106, 14, evento8);
        Peleador p13 = crearPeleador("Roman Reigns", "WWE", 40, 5, evento4);
        Peleador p14 = crearPeleador("Seth Rollins", "WWE", 38, 8, evento9);
        
        //1-
        ConsultasPeleadores.camposSeleccionados();
        System.out.println("-------------------");
        //2-
        ConsultasPeleadores.listarPorEstilo("Boxeo");
        System.out.println("-------------------");
        //3-Ordenados por nombre
        ConsultasPeleadores.listarPeleadoresOrdenados();
        System.out.println("-------------------");
        //4-para buscar datos exactos de alguien.
        ConsultasPeleadores.busquedaAproximada("Jon Jones");
        //5-para poner rango de victorias
        ConsultasPeleadores.rangoVictorias(25, 30);
        //6-
        ConsultasPeleadores.estadisticasGlobales();
        //7-para unir dos tablas y mostrar los campos de ellos.
        ConsultasPeleadores.listarPeleadoresYEventos();
        
        

        emf.close();
    }

    public static Peleador crearPeleador(String nombre, String estilo, Integer victorias, Integer derrotas, Evento evento) {
        EntityManager em = emf.createEntityManager();
        Peleador peleador = new Peleador(nombre, estilo);

        Estadistica stats = new Estadistica(victorias, derrotas);
        stats.setPeleador(peleador);
        peleador.getEstadisticas().add(stats);

     // Hibernate requiere que el objeto 'evento' esté gestionado o se vincule correctamente
        // Usamos merge si el evento viene de un EntityManager ya cerrado
     //   Evento eventoGestionado = em.merge(evento);
        
        
        peleador.getEventos().add(evento);
        evento.getPeleadores().add(peleador);

        em.getTransaction().begin();
        em.persist(peleador);
        em.getTransaction().commit();
        em.close();
        return peleador;
    }

    public static Evento crearEvento(String nombre) {
        EntityManager em = emf.createEntityManager();
        Evento evento = new Evento(nombre);
        em.getTransaction().begin();
        em.persist(evento);
        em.getTransaction().commit();
        em.close();
        return evento;
    }

    public static void leerPeleadores() {
        EntityManager em = emf.createEntityManager();
        List<Peleador> lista = em.createQuery("SELECT p FROM Peleador p", Peleador.class).getResultList();
        System.out.println("==== Lista de Peleadores ====");
        lista.forEach(System.out::println);
        System.out.println("=============================");
        em.close();
    }

    public static void leerEventos() {
        EntityManager em = emf.createEntityManager();
        List<Evento> lista = em.createQuery("SELECT e FROM Evento e", Evento.class).getResultList();
        System.out.println("==== Lista de Eventos ====");
        lista.forEach(e -> {
            System.out.println(e);
            e.getPeleadores().forEach(p -> System.out.println("  Participa: " + p.getNombre()));
        });
        System.out.println("=============================");
        em.close();
    }

    public static void actualizarPeleador(Long id, String nuevoNombre) {
        EntityManager em = emf.createEntityManager();
        Peleador peleador = em.find(Peleador.class, id);
        if (peleador != null) {
            em.getTransaction().begin();
            peleador.setNombre(nuevoNombre);
            em.getTransaction().commit();
            System.out.println("Peleador actualizado: " + peleador);
        } else {
            System.out.println("No existe ningún peleador con ID " + id);
        }
        em.close();
    }

    public static void eliminarTodosPeleadores() {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        List<Peleador> lista = em.createQuery("SELECT p FROM Peleador p", Peleador.class).getResultList();
        
        for (Peleador p : lista) {
            em.remove(p);
        }

        em.getTransaction().commit();
        em.close();
    }
    
    public static void eliminarPeleador(Long id) {
        EntityManager em = emf.createEntityManager();
        Peleador peleador = em.find(Peleador.class, id);
        if (peleador != null) {
            em.getTransaction().begin();
            em.remove(peleador);
            em.getTransaction().commit();
            System.out.println("Peleador eliminado: " + peleador);
        } else {
            System.out.println("No existe ningún peleador con ID " + id);
        }
        em.close();
    }

    public static void eliminarTodosEventos() {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.createQuery("DELETE FROM Evento").executeUpdate();
        em.getTransaction().commit();
        em.close();
    }
}
