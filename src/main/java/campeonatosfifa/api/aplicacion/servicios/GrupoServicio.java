package campeonatosfifa.api.aplicacion.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import campeonatosfifa.api.dominio.entidades.Grupo;
import campeonatosfifa.api.dominio.entidades.GrupoSeleccion;
import campeonatosfifa.api.dominio.entidades.GrupoSeleccionId;
import campeonatosfifa.api.infraestructura.repositorios.IGrupoRepositorio;
import campeonatosfifa.api.infraestructura.repositorios.IGrupoSeleccionRepositorio;

@Service
public class GrupoServicio {

    @Autowired
    private IGrupoRepositorio repositorio;

    @Autowired
    private IGrupoSeleccionRepositorio repositorioGrupoSeleccion;

    @Autowired
    private SeleccionServicio servicioSeleccion;

    public List<Grupo> listar() {
        return repositorio.findAll(Sort.by("nombre"));
    }

    public Grupo get(int id) {
        if (repositorio.findById(id).isPresent()) {
            return repositorio.getReferenceById(id);
        }
        return null;
    }

    public Grupo agregar(Grupo grupo) {
        grupo.setId(0);
        return repositorio.save(grupo);
    }

    public Grupo modificar(Grupo grupo) {
        if (repositorio.findById(grupo.getId()).isPresent()) {
            return repositorio.save(grupo);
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

    /********** Selecciones en grupo **********/

    public GrupoSeleccion agregarSeleccion(int idGrupo, int idSeleccion) {
        var grupo = get(idGrupo);
        var seleccion = servicioSeleccion.get(idSeleccion);
        if (grupo != null && seleccion != null) {
            var grupoSeleccion = new GrupoSeleccion(grupo, seleccion);
            return repositorioGrupoSeleccion.save(grupoSeleccion);
        }
        return null;
    }

    public boolean eliminarSeleccion(int idGrupo, int idSeleccion) {
        try {
            var id = new GrupoSeleccionId(idGrupo, idSeleccion);
            if (repositorioGrupoSeleccion.findById(id).isPresent()) {
                repositorioGrupoSeleccion.deleteById(id);
                return true;
            }
        } catch (Exception ex) {
        }
        return false;
    }
}
