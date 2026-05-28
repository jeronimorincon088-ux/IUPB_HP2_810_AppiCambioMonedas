package campeonatosfifa.api.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import campeonatosfifa.api.dominio.entidades.Estadio;

@Repository
public interface IEstadioRepositorio extends JpaRepository<Estadio, Integer>{

}
