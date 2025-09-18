package husj.referencia.controller;

import husj.referencia.model.dto.DatosDTO;
import husj.referencia.service.DatosService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/datos")
public class DatosController {
    private final DatosService datosService;

    public DatosController(DatosService datosService) {
        this.datosService = datosService;
    }

    // Listar con paginación manual
    @GetMapping
    public Page<DatosDTO> listar(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return datosService.listarDatos(page, size);
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public Optional<DatosDTO> obtenerPorId(@PathVariable Long id) {
        return datosService.buscarPorId(id);
    }

    // Crear nuevo
    @PostMapping
    public DatosDTO crear(@RequestBody DatosDTO datos) {
        return datosService.guardar(datos);
    }

    // Actualizar
    @PutMapping("/{id}")
    public DatosDTO actualizar(@PathVariable Long id, @RequestBody DatosDTO datos) {
        datos.setId(id);
        return datosService.guardar(datos);
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        datosService.eliminar(id);
    }
}
