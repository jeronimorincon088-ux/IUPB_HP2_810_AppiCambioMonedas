package campeonatosfifa.api.presentacion.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import campeonatosfifa.api.aplicacion.servicios.PaisMonedaServicio;
import campeonatosfifa.api.dominio.entidades.Seleccion;

@RestController
@RequestMapping("/api/paisesmoneda")
public class PaisMonedaControlador {

    @Autowired
    private PaisMonedaServicio servicio;

    @GetMapping("/")
    public List<Seleccion> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Seleccion get(@PathVariable int id) {
        return servicio.get(id);
    }

    @PostMapping("/")
    public Seleccion agregar(@RequestBody Seleccion pais) {
        return servicio.agregar(pais);
    }

    @PutMapping("/")
    public Seleccion modificar(@RequestBody Seleccion pais) {
        return servicio.modificar(pais);
    }

    @DeleteMapping("/{id}")
    public boolean eliminar(@PathVariable int id) {
        return servicio.eliminar(id);
    }
}
