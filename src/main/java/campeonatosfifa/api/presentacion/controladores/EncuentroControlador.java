package campeonatosfifa.api.presentacion.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import campeonatosfifa.api.aplicacion.servicios.EncuentroServicio;
import campeonatosfifa.api.dominio.entidades.Encuentro;

@RestController
@RequestMapping("/api/encuentros")
public class EncuentroControlador {

    @Autowired
    private EncuentroServicio servicio;

    @GetMapping("/")
    public List<Encuentro> listar() {
        return servicio.listar();
    }

    @GetMapping("/campeonato/{idCampeonato}")
    public List<Encuentro> listarPorCampeonato(@PathVariable int idCampeonato) {
        return servicio.listarPorCampeonato(idCampeonato);
    }

    @GetMapping("/{id}")
    public Encuentro get(@PathVariable int id) {
        return servicio.get(id);
    }

    @PostMapping("/")
    public Encuentro agregar(@RequestBody Encuentro encuentro) {
        return servicio.agregar(encuentro);
    }

    @PutMapping("/")
    public Encuentro modificar(@RequestBody Encuentro encuentro) {
        return servicio.modificar(encuentro);
    }

    @DeleteMapping("/{id}")
    public boolean eliminar(@PathVariable int id) {
        return servicio.eliminar(id);
    }
}
