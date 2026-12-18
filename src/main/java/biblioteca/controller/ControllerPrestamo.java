package biblioteca.controller;

import biblioteca.config.HibernateUtil;
import biblioteca.model.Ejemplar;
import biblioteca.model.Prestamo;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ControllerPrestamo {

    public boolean registrar(Prestamo prestamo) {
        boolean registrado = false;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            // transacción: el préstamo y el cambio de estado se guardan juntos o no se guarda ninguno
            session.beginTransaction();

            try {
                prestamo.getEjemplar().setEstado(Ejemplar.PRESTADO);
                session.persist(prestamo);
                session.merge(prestamo.getEjemplar());
                session.getTransaction().commit();
                registrado = true;
            } catch (Exception e) {
                session.getTransaction().rollback();
                System.out.println("Error al registrar el préstamo. No se guardó ningún cambio: " + e.getMessage());
            }
        } catch (Exception e) {
            System.out.println("Error al registrar el préstamo: " + e.getMessage());
        }
        return registrado;
    }

    public List<Prestamo> obtener() {
        List<Prestamo> listaPrestamos = new ArrayList<Prestamo>();

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            listaPrestamos = session.createQuery("FROM Prestamo ORDER BY idPrestamo", Prestamo.class).getResultList();
        } catch (Exception e) {
            System.out.println("Error al listar los préstamos: " + e.getMessage());
        }
        return listaPrestamos;
    }

    public Prestamo buscarPorId(int id) {
        Prestamo prestamo = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            prestamo = session.get(Prestamo.class, id);
        } catch (Exception e) {
            System.out.println("Error al buscar el préstamo: " + e.getMessage());
        }
        return prestamo;
    }

    public boolean registrarDevolucion(Prestamo prestamo) {
        boolean registrado = false;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            // transacción: el préstamo y el cambio de estado se guardan juntos o no se guarda ninguno
            session.beginTransaction();

            try {
                prestamo.getEjemplar().setEstado(Ejemplar.DISPONIBLE);
                prestamo.setFechaDevolucionReal(LocalDate.now());
                session.merge(prestamo);
                session.merge(prestamo.getEjemplar());
                session.getTransaction().commit();
                registrado = true;
            } catch (Exception e) {
                session.getTransaction().rollback();
                System.out.println("Error al registrar la devolución. No se guardó ningún cambio: " + e.getMessage());
            }
        } catch (Exception e) {
            System.out.println("Error al registrar la devolución: " + e.getMessage());
        }
        return registrado;
    }
}
