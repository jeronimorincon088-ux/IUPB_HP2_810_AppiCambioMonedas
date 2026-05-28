package campeonatosfifa.api.dominio.entidades;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "cambiomoneda")
@IdClass(CambioMonedaId.class)
public class CambioMoneda {

    @Id
    @ManyToOne
    @JoinColumn(name = "idmoneda", referencedColumnName = "id")
    private Moneda moneda;

    @Id
    private LocalDate fecha;

    @Column(name = "cambio")
    private float cambio;

    public CambioMoneda() {
    }

    public CambioMoneda(Moneda moneda, LocalDate fecha, float cambio) {
        this.moneda = moneda;
        this.fecha = fecha;
        this.cambio = cambio;
    }

    public Moneda getMoneda() {
        return moneda;
    }

    public void setMoneda(Moneda moneda) {
        this.moneda = moneda;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public float getCambio() {
        return cambio;
    }

    public void setCambio(float cambio) {
        this.cambio = cambio;
    }

}
