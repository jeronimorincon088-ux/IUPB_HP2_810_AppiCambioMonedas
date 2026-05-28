package campeonatosfifa.api.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import campeonatosfifa.api.dominio.entidades.Moneda;

@Repository
public interface IMonedaRepositorio extends JpaRepository<Moneda, Integer> {

}
