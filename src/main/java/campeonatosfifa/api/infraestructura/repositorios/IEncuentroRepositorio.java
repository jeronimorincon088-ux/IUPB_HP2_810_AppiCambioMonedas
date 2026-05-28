package campeonatosfifa.api.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import campeonatosfifa.api.dominio.entidades.Encuentro;

@Repository
public interface IEncuentroRepositorio extends JpaRepository<Encuentro, Integer> {

    java.util.List<Encuentro> findByCampeonatoId(int idCampeonato);
}
