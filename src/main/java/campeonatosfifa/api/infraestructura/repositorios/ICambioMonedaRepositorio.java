package campeonatosfifa.api.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import campeonatosfifa.api.dominio.entidades.CambioMoneda;
import campeonatosfifa.api.dominio.entidades.CambioMonedaId;

@Repository
public interface ICambioMonedaRepositorio extends JpaRepository<CambioMoneda, CambioMonedaId> {

}
