package campeonatosfifa.api.aplicacion.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import campeonatosfifa.api.dominio.entidades.Encuentro;
import campeonatosfifa.api.infraestructura.repositorios.IEncuentroRepositorio;

@Service
public class EncuentroServicio {

    @Autowired
    private IEncuentroRepositorio repositorio;

    public List<Encuentro> listar() {
        return repositorio.findAll(Sort.by("fecha"));
    }

    public List<Encuentro> listarPorCampeonato(int idCampeonato) {
        return repositorio.findByCampeonatoId(idCampeonato);
    }

    public Encuentro get(int id) {
        if (repositorio.findById(id).isPresent()) {
            return repositorio.getReferenceById(id);
        }
        return null;
    }

    public Encuentro agregar(Encuentro encuentro) {
        encuentro.setId(0);
        return repositorio.save(encuentro);
    }

    public Encuentro modificar(Encuentro encuentro) {
        if (repositorio.findById(encuentro.getId()).isPresent()) {
            return repositorio.save(encuentro);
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
