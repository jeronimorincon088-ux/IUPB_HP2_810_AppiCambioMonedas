package campeonatosfifa.api.dominio.entidades;

import java.io.Serializable;
import java.util.Objects;

public class CampeonatoPaisId implements Serializable {

    private int campeonato;
    private int pais;

    public CampeonatoPaisId() {
    }

    public CampeonatoPaisId(int campeonato, int pais) {
        this.campeonato = campeonato;
        this.pais = pais;
    }

    public int getCampeonato() {
        return campeonato;
    }

    public void setCampeonato(int campeonato) {
        this.campeonato = campeonato;
    }

    public int getPais() {
        return pais;
    }

    public void setPais(int pais) {
        this.pais = pais;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CampeonatoPaisId)) return false;
        CampeonatoPaisId that = (CampeonatoPaisId) o;
        return campeonato == that.campeonato && pais == that.pais;
    }

    @Override
    public int hashCode() {
        return Objects.hash(campeonato, pais);
    }
}
