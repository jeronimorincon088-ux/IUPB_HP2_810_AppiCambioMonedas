package campeonatosfifa.api.dominio.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "pais")
public class Seleccion {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "secuencia_pais")
    @SequenceGenerator(name = "secuencia_pais", sequenceName = "secuencia_pais", allocationSize = 1)
    @Column(name = "id")
    private int id;

    @Column(name = "pais", length = 100, nullable = false, unique = true)
    private String nombre;

    @Column(name = "entidad")
    private String entidad;

    @Column(name = "codigoalfa2", length = 5)
    private String codigoalfa2;

    @Column(name = "codigoalfa3", length = 5)
    private String codigoalfa3;

    @ManyToOne
    @JoinColumn(name = "idmoneda", referencedColumnName = "id")
    private Moneda moneda;

    public Seleccion() {
    }

    public Seleccion(int id, String nombre, String entidad) {
        this.id = id;
        this.nombre = nombre;
        this.entidad = entidad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEntidad() {
        return entidad;
    }

    public void setEntidad(String entidad) {
        this.entidad = entidad;
    }

    public String getCodigoalfa2() {
        return codigoalfa2;
    }

    public void setCodigoalfa2(String codigoalfa2) {
        this.codigoalfa2 = codigoalfa2;
    }

    public String getCodigoalfa3() {
        return codigoalfa3;
    }

    public void setCodigoalfa3(String codigoalfa3) {
        this.codigoalfa3 = codigoalfa3;
    }

    public Moneda getMoneda() {
        return moneda;
    }

    public void setMoneda(Moneda moneda) {
        this.moneda = moneda;
    }
}
