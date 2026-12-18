package biblioteca.model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "EJEMPLAR")
public class Ejemplar {

    public static final String DISPONIBLE = "Disponible";
    public static final String PRESTADO = "Prestado";

    @EmbeddedId
    private EjemplarId id;
    private String estado;

    public Ejemplar(String isbn, int nroEjemplar, String estado) {
        this.id = new EjemplarId(isbn, nroEjemplar);
        this.estado = estado;
    }

    public Ejemplar() { }

    public String getIsbn() {
        return id.getIsbn();
    }

    public int getNroEjemplar() {
        return id.getNroEjemplar();
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
