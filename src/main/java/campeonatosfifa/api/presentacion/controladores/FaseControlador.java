package campeonatosfifa.api.presentacion.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import campeonatosfifa.api.aplicacion.servicios.FaseServicio;
import campeonatosfifa.api.dominio.entidades.Fase;

@RestController
@RequestMapping("/api/fases")
public class FaseControlador {

    @Autowired
    private FaseServicio servicio;

    @GetMapping("/")
    public List<Fase> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Fase get(@PathVariable int id) {
        return servicio.get(id);
    }

    @PostMapping("/")
    public Fase agregar(@RequestBody Fase fase) {
        return servicio.agregar(fase);
    }

    @PutMapping("/")
    public Fase modificar(@RequestBody Fase fase) {
        return servicio.modificar(fase);
    }

    @DeleteMapping("/{id}")
    public boolean eliminar(@PathVariable int id) {
        return servicio.eliminar(id);
    }
}
