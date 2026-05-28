package campeonatosfifa.api.aplicacion.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import campeonatosfifa.api.dominio.entidades.Ciudad;
import campeonatosfifa.api.infraestructura.repositorios.ICiudadRepositorio;

@Service
public class CiudadServicio {

    @Autowired
    private ICiudadRepositorio repositorio;

    public List<Ciudad> listar() {
        return repositorio.findAll(Sort.by("nombre"));
    }

    public Ciudad get(int id) {
        if (repositorio.findById(id).isPresent()) {
            return repositorio.getReferenceById(id);
        }
        return null;
    }

    public Ciudad agregar(Ciudad ciudad) {
        ciudad.setId(0);
        return repositorio.save(ciudad);
    }

    public Ciudad modificar(Ciudad ciudad) {
        if (repositorio.findById(ciudad.getId()).isPresent()) {
            return repositorio.save(ciudad);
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
}
