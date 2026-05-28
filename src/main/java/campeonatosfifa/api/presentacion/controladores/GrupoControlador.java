package campeonatosfifa.api.presentacion.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import campeonatosfifa.api.aplicacion.servicios.GrupoServicio;
import campeonatosfifa.api.dominio.entidades.Grupo;
import campeonatosfifa.api.dominio.entidades.GrupoSeleccion;

@RestController
@RequestMapping("/api/grupos")
public class GrupoControlador {

    @Autowired
    private GrupoServicio servicio;

    @GetMapping("/")
    public List<Grupo> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Grupo get(@PathVariable int id) {
        return servicio.get(id);
    }

    @PostMapping("/")
    public Grupo agregar(@RequestBody Grupo grupo) {
        return servicio.agregar(grupo);
    }

    @PutMapping("/")
    public Grupo modificar(@RequestBody Grupo grupo) {
        return servicio.modificar(grupo);
    }

    @DeleteMapping("/{id}")
    public boolean eliminar(@PathVariable int id) {
        return servicio.eliminar(id);
    }

    /********** Selecciones en grupo **********/

    @PostMapping("/selecciones/{idGrupo}/{idSeleccion}")
    public GrupoSeleccion agregarSeleccion(@PathVariable int idGrupo, @PathVariable int idSeleccion) {
        return servicio.agregarSeleccion(idGrupo, idSeleccion);
    }

    @DeleteMapping("/selecciones/{idGrupo}/{idSeleccion}")
    public boolean eliminarSeleccion(@PathVariable int idGrupo, @PathVariable int idSeleccion) {
        return servicio.eliminarSeleccion(idGrupo, idSeleccion);
    }
}
