package campeonatosfifa.api.aplicacion.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import campeonatosfifa.api.dominio.entidades.Estadio;
import campeonatosfifa.api.infraestructura.repositorios.IEstadioRepositorio;

@Service
public class EstadioServicio {

    @Autowired
    private IEstadioRepositorio repositorio;

    public List<Estadio> listar() {
        return repositorio.findAll(Sort.by("nombre"));
    }

    public Estadio get(int id) {
        if (repositorio.findById(id).isPresent()) {
            return repositorio.getReferenceById(id);
        }
        return null;
    }

    public Estadio agregar(Estadio estadio) {
        estadio.setId(0);
        return repositorio.save(estadio);
    }

    public Estadio modificar(Estadio estadio) {
        if (repositorio.findById(estadio.getId()).isPresent()) {
            return repositorio.save(estadio);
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
