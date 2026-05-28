package campeonatosfifa.api.presentacion.controladores;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import campeonatosfifa.api.aplicacion.servicios.CambioMonedaServicio;
import campeonatosfifa.api.dominio.entidades.CambioMoneda;

@RestController
@RequestMapping("/api/cambiosmoneda")
public class CambioMonedaControlador {

    @Autowired
    private CambioMonedaServicio servicio;

    @GetMapping("/")
    public List<CambioMoneda> listar() {
        return servicio.listar();
    }

    @GetMapping("/{idMoneda}/{fecha}")
    public CambioMoneda get(@PathVariable int idMoneda, @PathVariable LocalDate fecha) {
        return servicio.get(idMoneda, fecha);
    }

    @PostMapping("/")
    public CambioMoneda agregar(@RequestBody CambioMoneda cambioMoneda) {
        return servicio.agregar(cambioMoneda);
    }

    @PutMapping("/")
    public CambioMoneda modificar(@RequestBody CambioMoneda cambioMoneda) {
        return servicio.modificar(cambioMoneda);
    }

    @DeleteMapping("/{idMoneda}/{fecha}")
    public boolean eliminar(@PathVariable int idMoneda, @PathVariable LocalDate fecha) {
        return servicio.eliminar(idMoneda, fecha);
    }
}
