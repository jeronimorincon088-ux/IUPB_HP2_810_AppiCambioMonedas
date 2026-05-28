package campeonatosfifa.api.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import campeonatosfifa.api.dominio.entidades.Fase;

@Repository
public interface IFaseRepositorio extends JpaRepository<Fase, Integer>{

}
