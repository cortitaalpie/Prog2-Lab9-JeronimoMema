package biblioteca.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
@Table(name = "SOCIO")
public class Socio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name= "id_socio")
    private int idSocio;
    private String nombre;
    @Column(name = "DNI")
    private String dni;
    private String telefono;
    @Column(name = "fecha_alta")
    private LocalDate fechaAlta;

    public Socio() { }

    public Socio(int idSocio, String nombre, String dni, String telefono, LocalDate fechaAlta) {
        this.idSocio = idSocio;
        this.nombre = nombre;
        this.dni = dni;
        this.telefono = telefono;
        this.fechaAlta = fechaAlta;
    }

    public Socio(String nombre, String dni, String telefono, LocalDate fechaAlta) {
        this.nombre = nombre;
        this.dni = dni;
        this.telefono = telefono;
        this.fechaAlta = fechaAlta;
    }

    public int getIdSocio() {
        return idSocio;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "ID: " + idSocio +
                "\nNombre: " + nombre +
                "\nDNI: " + dni +
                "\nTeléfono: " + telefono +
                "\nFecha de alta: " + fechaAlta;
    }
}
