package biblioteca.controller;

import biblioteca.config.HibernateUtil;
import biblioteca.model.Libro;
import org.hibernate.Session;

import java.util.ArrayList;
import java.util.List;

public class ControllerLibro {

    public boolean agregar(Libro libro) {
        boolean agregado = true;

        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            session.beginTransaction();
            session.persist(libro);
            session.getTransaction().commit();

        }catch (Exception e){
            System.out.println("Error al agregar el libro: " + e.getMessage());
            agregado = false;
        }
        return agregado;
    }

    public List<Libro> obtener() {
        List<Libro> listaLibros = new ArrayList<Libro>();

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            listaLibros = session.createQuery("FROM Libro ORDER BY titulo", Libro.class).getResultList();
        } catch (Exception e) {
            System.out.println("Error al listar los libros: " + e.getMessage());
        }
        return listaLibros;
    }

    public boolean modificar(Libro libro) {
        boolean modificado = false;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            session.merge(libro);
            session.getTransaction().commit();
            modificado = true;
        } catch (Exception e) {
            System.out.println("Error al modificar el libro: " + e.getMessage());
        }
        return modificado;
    }

    public boolean eliminar(Libro libro) {
        boolean eliminado = false;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            Libro libroEliminar = session.get(Libro.class, libro.getIsbn());
            session.remove(libroEliminar);
            session.getTransaction().commit();
            eliminado = true;
        } catch (Exception e) {
            System.out.println("Error al eliminar el libro: " + e.getMessage());
        }
        return eliminado;
    }

    public static Libro buscarPorIsbn(String isbn) {
        Libro libro = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            libro = session.get(Libro.class, isbn);
        } catch (Exception e) {
            System.out.println("Error al buscar el libro: " + e.getMessage());
        }
        return libro;
    }

    public int contarPrestamos(String isbn) {
        int cantidad = -1;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Long prestamos = session.createQuery("SELECT COUNT(*) FROM Prestamo WHERE ejemplar.id.isbn = :isbn", Long.class).setParameter("isbn", isbn).getSingleResult();
            cantidad = prestamos.intValue();
        } catch (Exception e) {
            System.out.println("Error al contar los préstamos del libro: " + e.getMessage());
        }
        return cantidad;
    }

    public int contarEjemplares(String isbn) {
        int cantidad = -1;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Long ejemplares = session.createQuery("SELECT COUNT(*) FROM Ejemplar WHERE id.isbn = :isbn", Long.class).setParameter("isbn", isbn).getSingleResult();
            cantidad = ejemplares.intValue();
        } catch (Exception e) {
            System.out.println("Error al contar los ejemplares del libro: " + e.getMessage());
        }
        return cantidad;
    }
}
