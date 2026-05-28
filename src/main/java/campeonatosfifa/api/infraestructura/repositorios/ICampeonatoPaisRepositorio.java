package campeonatosfifa.api.infraestructura.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import campeonatosfifa.api.dominio.entidades.CampeonatoPais;
import campeonatosfifa.api.dominio.entidades.CampeonatoPaisId;

@Repository
public interface ICampeonatoPaisRepositorio extends JpaRepository<CampeonatoPais, CampeonatoPaisId> {

    List<CampeonatoPais> findByCampeonatoId(int idCampeonato);
}
