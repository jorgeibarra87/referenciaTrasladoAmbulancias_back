package husj.referencia.controller;

import husj.referencia.model.dto.DatosDTO;
import husj.referencia.model.dto.FiltroDocumentoRequest;
import husj.referencia.model.dto.FiltroFechaRequest;
import husj.referencia.service.DatosService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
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

    // endpoint para filtrar por rango de fechas
    @GetMapping("/filtro-fecha")
    public ResponseEntity<List<DatosDTO>> filtrarPorFecha(@Valid @RequestBody FiltroFechaRequest filtro) {

        if (filtro.getFechaInicio().isAfter(filtro.getFechaFin())) {
            return ResponseEntity.badRequest().build();
        }

        List<DatosDTO> resultado = datosService.listarDatosPorRangoFecha(
                filtro.getFechaInicio(),
                filtro.getFechaFin()
        );

        return ResponseEntity.ok(resultado);
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public Optional<DatosDTO> obtenerPorId(@PathVariable Long id) {
        return datosService.buscarPorId(id);
    }

    //endpoint GET para buscar por documento
    @GetMapping("/por-documento")
    public ResponseEntity<List<DatosDTO>> buscarPorDocumento(@Valid @RequestBody FiltroDocumentoRequest filtro) {
        List<DatosDTO> resultado = datosService.buscarPorDocumento(filtro.getDocumento());
        return ResponseEntity.ok(resultado);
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
