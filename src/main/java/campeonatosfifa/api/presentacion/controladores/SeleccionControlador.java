package campeonatosfifa.api.presentacion.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import campeonatosfifa.api.aplicacion.servicios.SeleccionServicio;
import campeonatosfifa.api.dominio.entidades.Seleccion;

@RestController
@RequestMapping("/api/selecciones")
public class SeleccionControlador {

    @Autowired
    private SeleccionServicio servicio;

    @GetMapping("/")
    public List<Seleccion> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Seleccion get(@PathVariable int id) {
        return servicio.get(id);
    }

    @PostMapping("/")
    public Seleccion agregar(@RequestBody Seleccion seleccion) {
        return servicio.agregar(seleccion);
    }

    @PutMapping("/")
    public Seleccion modificar(@RequestBody Seleccion seleccion) {
        return servicio.modificar(seleccion);
    }

    @DeleteMapping("/{id}")
    public boolean eliminar(@PathVariable int id) {
        return servicio.eliminar(id);
    }
}
