package husj.referencia.controller;

import husj.referencia.model.dto.IngresoDTO;
import husj.referencia.service.IngresoService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/ingresos")
public class IngresoController {
    private final IngresoService ingresoService;

    public IngresoController(IngresoService ingresoService) {
        this.ingresoService = ingresoService;
    }

    // Listar con paginación manual
    @GetMapping
    public Page<IngresoDTO> listar(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ingresoService.ListarIngreso(page, size);
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public Optional<IngresoDTO> obtenerPorId(@PathVariable Long id) {
        return ingresoService.buscarPorId(id);
    }

    // Crear nuevo
    @PostMapping
    public IngresoDTO crear(@RequestBody IngresoDTO ingreso) {
        return ingresoService.guardar(ingreso);
    }

    // Actualizar
    @PutMapping("/{id}")
    public IngresoDTO actualizar(@PathVariable Long id, @RequestBody IngresoDTO ingreso) {
        ingreso.setId(id);
        return ingresoService.guardar(ingreso);
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        ingresoService.eliminar(id);
    }
}
