package campeonatosfifa.api.presentacion.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import campeonatosfifa.api.aplicacion.servicios.CampeonatoServicio;
import campeonatosfifa.api.dominio.entidades.Campeonato;
import campeonatosfifa.api.dominio.entidades.CampeonatoPais;

@RestController
@RequestMapping("/api/campeonatos")
public class CampeonatoControlador {

    @Autowired
    private CampeonatoServicio servicio;

    @GetMapping("/")
    public List<Campeonato> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Campeonato get(@PathVariable int id) {
        return servicio.get(id);
    }

    @PostMapping("/")
    public Campeonato agregar(@RequestBody Campeonato campeonato) {
        return servicio.agregar(campeonato);
    }

    @PutMapping("/")
    public Campeonato modificar(@RequestBody Campeonato campeonato) {
        return servicio.modificar(campeonato);
    }

    @DeleteMapping("/{id}")
    public boolean eliminar(@PathVariable int id) {
        return servicio.eliminar(id);
    }

    /********** Paises Organizadores **********/

    @GetMapping("/paises/{idCampeonato}")
    public List<CampeonatoPais> listarPaises(@PathVariable int idCampeonato) {
        return servicio.listarPaises(idCampeonato);
    }

    @PostMapping("/paises/{idCampeonato}/{idPais}")
    public CampeonatoPais agregarPais(@PathVariable int idCampeonato, @PathVariable int idPais) {
        return servicio.actualizarPais(idCampeonato, idPais);
    }

    @DeleteMapping("/paises/{idCampeonato}/{idPais}")
    public boolean eliminarPais(@PathVariable int idCampeonato, @PathVariable int idPais) {
        return servicio.eliminarPais(idCampeonato, idPais);
    }
}
