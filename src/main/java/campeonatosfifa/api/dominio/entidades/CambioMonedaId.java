package campeonatosfifa.api.dominio.entidades;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public class CambioMonedaId implements Serializable {

    private int moneda;
    private LocalDate fecha;

    public CambioMonedaId() {
    }

    public CambioMonedaId(int moneda, LocalDate fecha) {
        this.moneda = moneda;
        this.fecha = fecha;
    }

    public int getMoneda() {
        return moneda;
    }

    public void setMoneda(int moneda) {
        this.moneda = moneda;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CambioMonedaId)) return false;
        CambioMonedaId that = (CambioMonedaId) o;
        return moneda == that.moneda && Objects.equals(fecha, that.fecha);
    }

    @Override
    public int hashCode() {
        return Objects.hash(moneda, fecha);
    }
}
