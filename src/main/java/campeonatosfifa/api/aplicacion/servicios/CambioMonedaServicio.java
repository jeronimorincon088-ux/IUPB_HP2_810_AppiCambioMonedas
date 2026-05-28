package campeonatosfifa.api.aplicacion.servicios;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import campeonatosfifa.api.dominio.entidades.CambioMoneda;
import campeonatosfifa.api.dominio.entidades.CambioMonedaId;
import campeonatosfifa.api.infraestructura.repositorios.ICambioMonedaRepositorio;

@Service
public class CambioMonedaServicio {

    @Autowired
    private ICambioMonedaRepositorio repositorio;

    @Autowired
    private MonedaServicio servicioMoneda;

    public List<CambioMoneda> listar() {
        return repositorio.findAll();
    }

    public CambioMoneda get(int idMoneda, LocalDate fecha) {
        var id = new CambioMonedaId(idMoneda, fecha);
        if (repositorio.findById(id).isPresent()) {
            return repositorio.getReferenceById(id);
        }
        return null;
    }

    public CambioMoneda agregar(CambioMoneda cambioMoneda) {
        return repositorio.save(cambioMoneda);
    }

    public CambioMoneda modificar(CambioMoneda cambioMoneda) {
        var id = new CambioMonedaId(cambioMoneda.getMoneda().getId(), cambioMoneda.getFecha());
        if (repositorio.findById(id).isPresent()) {
            return repositorio.save(cambioMoneda);
        }
        return null;
    }

    public boolean eliminar(int idMoneda, LocalDate fecha) {
        try {
            var id = new CambioMonedaId(idMoneda, fecha);
            if (repositorio.findById(id).isPresent()) {
                repositorio.deleteById(id);
                return true;
            }
        } catch (Exception ex) {
        }
        return false;
    }
}
