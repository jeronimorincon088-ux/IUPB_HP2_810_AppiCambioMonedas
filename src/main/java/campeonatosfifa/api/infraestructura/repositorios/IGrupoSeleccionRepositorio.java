package campeonatosfifa.api.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import campeonatosfifa.api.dominio.entidades.GrupoSeleccion;
import campeonatosfifa.api.dominio.entidades.GrupoSeleccionId;

@Repository
public interface IGrupoSeleccionRepositorio extends JpaRepository<GrupoSeleccion, GrupoSeleccionId>{

}
