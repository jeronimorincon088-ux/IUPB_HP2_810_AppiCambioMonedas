package campeonatosfifa.api.aplicacion.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import campeonatosfifa.api.dominio.entidades.Campeonato;
import campeonatosfifa.api.dominio.entidades.CampeonatoPais;
import campeonatosfifa.api.dominio.entidades.CampeonatoPaisId;
import campeonatosfifa.api.infraestructura.repositorios.ICampeonatoPaisRepositorio;
import campeonatosfifa.api.infraestructura.repositorios.ICampeonatoRepositorio;

@Service
public class CampeonatoServicio {

    @Autowired
    private ICampeonatoRepositorio repositorio;

    @Autowired
    private ICampeonatoPaisRepositorio repositorioPais;

    @Autowired
    private SeleccionServicio servicioSeleccion;

    public List<Campeonato> listar() {
        return repositorio.findAll(Sort.by("nombre"));
    }

    public Campeonato get(int id) {
        if (repositorio.findById(id).isPresent()) {
            return repositorio.getReferenceById(id);
        }
        return null;
    }

    public Campeonato agregar(Campeonato campeonato) {
        campeonato.setId(0);
        return repositorio.save(campeonato);
    }

    public Campeonato modificar(Campeonato campeonato) {
        if (repositorio.findById(campeonato.getId()).isPresent()) {
            return repositorio.save(campeonato);
        }
        return null;
    }

    public boolean eliminar(int id) {
        try {
            if (repositorio.findById(id).isPresent()) {
                repositorio.deleteById(id);
                return true;
            }
        } catch (Exception ex) {
        }
        return false;
    }

    /********** Paises Organizadores **********/

    public List<CampeonatoPais> listarPaises(int idCampeonato) {
        return repositorioPais.findByCampeonatoId(idCampeonato);
    }

    public CampeonatoPais actualizarPais(int idCampeonato, int idPais) {
        var campeonato = get(idCampeonato);
        var pais = servicioSeleccion.get(idPais);
        if (campeonato != null && pais != null) {
            var campeonatoPais = new CampeonatoPais(campeonato, pais);
            return repositorioPais.save(campeonatoPais);
        }
        return null;
    }

    public boolean eliminarPais(int idCampeonato, int idPais) {
        try {
            var campeonatoPaisId = new CampeonatoPaisId(idCampeonato, idPais);
            if (repositorioPais.findById(campeonatoPaisId).isPresent()) {
                repositorioPais.deleteById(campeonatoPaisId);
                return true;
            }
        } catch (Exception ex) {
        }
        return false;
    }
}
