package campeonatosfifa.api.presentacion.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import campeonatosfifa.api.aplicacion.servicios.EstadioServicio;
import campeonatosfifa.api.dominio.entidades.Estadio;

@RestController
@RequestMapping("/api/estadios")
public class EstadioControlador {

    @Autowired
    private EstadioServicio servicio;

    @GetMapping("/")
    public List<Estadio> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Estadio get(@PathVariable int id) {
        return servicio.get(id);
    }

    @PostMapping("/")
    public Estadio agregar(@RequestBody Estadio estadio) {
        return servicio.agregar(estadio);
    }

    @PutMapping("/")
    public Estadio modificar(@RequestBody Estadio estadio) {
        return servicio.modificar(estadio);
    }

    @DeleteMapping("/{id}")
    public boolean eliminar(@PathVariable int id) {
        return servicio.eliminar(id);
    }
}
