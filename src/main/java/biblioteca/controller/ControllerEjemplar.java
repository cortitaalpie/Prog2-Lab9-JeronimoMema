package biblioteca.controller;

import biblioteca.model.Ejemplar;
import biblioteca.model.EjemplarId;
import org.hibernate.Session;
import biblioteca.config.HibernateUtil;

import java.util.ArrayList;
import java.util.List;

public class ControllerEjemplar {

    public boolean agregar(Ejemplar ejemplar) {
        boolean agregado = false;

        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            session.beginTransaction();
            session.persist(ejemplar);
            session.getTransaction().commit();

            agregado = true;
        }catch (Exception e){
            System.out.println("Error al agregar el ejemplar: " + e.getMessage());
        }
        return agregado;
    }

    public List<Ejemplar> obtenerPorLibro(String isbn) {
        List<Ejemplar> ejemplares = new ArrayList<>();

        try(Session session = HibernateUtil.getSessionFactory().openSession()){
             ejemplares = session.createQuery("FROM Ejemplar WHERE id.isbn = :isbn", Ejemplar.class).setParameter("isbn", isbn).getResultList();
        }catch (Exception e){
            System.out.println("Error al listar los ejemplares: " + e.getMessage());
        }
        
        return ejemplares;
    }

    public boolean modificar(Ejemplar ejemplar) {
        boolean modificado = false;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            session.merge(ejemplar);
            session.getTransaction().commit();
            modificado = true;
        } catch (Exception e) {
            System.out.println("Error al modificar el estado: " + e.getMessage());
        }
        return modificado;
    }

    public Ejemplar buscar(String isbn, int nroEjemplar) {
        EjemplarId id = new EjemplarId(isbn, nroEjemplar);
        Ejemplar nuevoEjemplar = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()){
            nuevoEjemplar = session.get(Ejemplar.class, id);
        }catch (Exception e){
            System.out.println("Error al buscar el ejemplar: " + e.getMessage());
        }
        return nuevoEjemplar;
    }
}
