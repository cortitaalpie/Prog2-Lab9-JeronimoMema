package biblioteca.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "PRESTAMO")
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_prestamo")
    private int idPrestamo;

    @ManyToOne
    @JoinColumn(name = "id_socio")
    private Socio socio;

    // la clave de Ejemplar es compuesta, así que la relación usa las dos columnas
    @ManyToOne
    @JoinColumns({
            @JoinColumn(name = "ISBN", referencedColumnName = "ISBN"),
            @JoinColumn(name = "nro_ejemplar", referencedColumnName = "nro_ejemplar")
    })
    private Ejemplar ejemplar;

    @Column(name = "fecha_prestamo")
    private LocalDate fechaPrestamo;

    @Column(name = "fecha_devolucion_prevista")
    private LocalDate fechaDevolucionPrevista;

    @Column(name = "fecha_devolucion_real")
    private LocalDate fechaDevolucionReal;

    public Prestamo() { }

    public Prestamo(Socio socio, Ejemplar ejemplar, LocalDate fechaPrestamo, LocalDate fechaDevolucionPrevista) {
        this.socio = socio;
        this.ejemplar = ejemplar;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucionPrevista = fechaDevolucionPrevista;
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public int getIdSocio() {
        return socio.getIdSocio();
    }

    public String getIsbn() {
        return ejemplar.getIsbn();
    }

    public int getNroEjemplar() {
        return ejemplar.getNroEjemplar();
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucionPrevista() {
        return fechaDevolucionPrevista;
    }

    public LocalDate getFechaDevolucionReal() {
        return fechaDevolucionReal;
    }

    public Socio getSocio() {
        return socio;
    }

    public Ejemplar getEjemplar() {
        return ejemplar;
    }

    public void setFechaDevolucionReal(LocalDate fechaDevolucionReal) {
        this.fechaDevolucionReal = fechaDevolucionReal;
    }
}
