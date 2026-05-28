package campeonatosfifa.api.aplicacion.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import campeonatosfifa.api.dominio.entidades.Fase;
import campeonatosfifa.api.infraestructura.repositorios.IFaseRepositorio;

@Service
public class FaseServicio {

    @Autowired
    private IFaseRepositorio repositorio;

    public List<Fase> listar() {
        return repositorio.findAll(Sort.by("nombre"));
    }

    public Fase get(int id) {
        if (repositorio.findById(id).isPresent()) {
            return repositorio.getReferenceById(id);
        }
        return null;
    }

    public Fase agregar(Fase fase) {
        fase.setId(0);
        return repositorio.save(fase);
    }

    public Fase modificar(Fase fase) {
        if (repositorio.findById(fase.getId()).isPresent()) {
            return repositorio.save(fase);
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
