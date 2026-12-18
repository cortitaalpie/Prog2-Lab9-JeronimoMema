package biblioteca.controller;

import biblioteca.config.HibernateUtil;
import biblioteca.model.Socio;
import org.hibernate.Session;

import java.util.ArrayList;
import java.util.List;

public class ControllerSocio {

    public boolean agregar(Socio socio) {
        boolean agregado = false;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            session.persist(socio);
            session.getTransaction().commit();
            agregado = true;
        } catch (Exception e) {
            System.out.println("Error al agregar el socio: " + e.getMessage());
        }
        return agregado;
    }

    public List<Socio> obtener() {
        List<Socio> listaSocios = new ArrayList<Socio>();

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            listaSocios = session.createQuery("FROM Socio ORDER BY idSocio", Socio.class).getResultList();
        } catch (Exception e) {
            System.out.println("Error al listar los socios: " + e.getMessage());
        }
        return listaSocios;
    }

    public boolean modificar(Socio socio) {
        boolean modificado = false;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            session.merge(socio);
            session.getTransaction().commit();
            modificado = true;
        } catch (Exception e) {
            System.out.println("Error al modificar el socio: " + e.getMessage());
        }
        return modificado;
    }

    public boolean eliminar(Socio socio) {
        boolean eliminado = false;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            Socio socioEliminar = session.get(Socio.class, socio.getIdSocio());
            session.remove(socioEliminar);
            session.getTransaction().commit();
            eliminado = true;
        } catch (Exception e) {
            System.out.println("Error al eliminar el socio: " + e.getMessage());
        }
        return eliminado;
    }

    public Socio buscarPorDni(String dni) {
        Socio socio = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<Socio> listado = session.createQuery("FROM Socio WHERE dni = :dni", Socio.class).setParameter("dni", dni).getResultList();

            if (!listado.isEmpty()) {
                socio = listado.get(0);
            }
        } catch (Exception e) {
            System.out.println("Error al buscar el socio: " + e.getMessage());
        }
        return socio;
    }

    public Socio buscarPorId(int idSocio) {
        Socio socio = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            socio = session.get(Socio.class, idSocio);
        } catch (Exception e) {
            System.out.println("Error al buscar el socio: " + e.getMessage());
        }
        return socio;
    }

    public int contarPrestamos(int idSocio) {
        int cantidad = -1;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Long prestamos = session.createQuery("SELECT COUNT(*) FROM Prestamo WHERE socio.idSocio = :idSocio", Long.class).setParameter("idSocio", idSocio).getSingleResult();
            cantidad = prestamos.intValue();
        } catch (Exception e) {
            System.out.println("Error al contar los préstamos del socio: " + e.getMessage());
        }
        return cantidad;
    }
}
