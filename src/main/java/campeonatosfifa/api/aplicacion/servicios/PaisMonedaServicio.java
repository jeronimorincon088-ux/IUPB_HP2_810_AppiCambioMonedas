package campeonatosfifa.api.aplicacion.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import campeonatosfifa.api.dominio.entidades.Seleccion;
import campeonatosfifa.api.infraestructura.repositorios.ISeleccionRepositorio;

@Service
public class PaisMonedaServicio {

    @Autowired
    private ISeleccionRepositorio repositorio;

    public List<Seleccion> listar() {
        return repositorio.findAll(Sort.by("nombre"));
    }

    public Seleccion get(int id) {
        if (repositorio.findById(id).isPresent()) {
            return repositorio.getReferenceById(id);
        }
        return null;
    }

    public Seleccion agregar(Seleccion pais) {
        pais.setId(0);
        return repositorio.save(pais);
    }

    public Seleccion modificar(Seleccion pais) {
        if (repositorio.findById(pais.getId()).isPresent()) {
            return repositorio.save(pais);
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
