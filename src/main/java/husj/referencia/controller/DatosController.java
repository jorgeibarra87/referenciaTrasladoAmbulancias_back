package husj.referencia.controller;

import husj.referencia.model.dto.DatosDTO;
import husj.referencia.model.dto.FiltroDocumentoRequest;
import husj.referencia.model.dto.FiltroFechaRequest;
import husj.referencia.service.DatosService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@SecurityRequirement(name = "Bearer Authentication")
@RestController
@RequestMapping("/datos")
@Tag(name = "Datos", description = "Operaciones para realizar consultas de información de pacientes de referencia")
public class DatosController {
    private final DatosService datosService;

    public DatosController(DatosService datosService) {
        this.datosService = datosService;
    }

    // Listar con paginación manual
    @Operation(summary = "Obtener Datos paginados", description = "Devuelve una lista de datos de los pacientes de referencia paginados en los parámetros se pasa la pagina y el tamaño) .",
            tags={"Datos"})
    @GetMapping
    public Page<DatosDTO> listar(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return datosService.listarDatos(page, size);
    }

    // endpoint para filtrar por rango de fechas
    @Operation(summary = "Obtener Datos filtrados", description = "Devuelve una lista de datos de los pacientes de referencia filtrados en un rango de fechas) .",
            tags={"Datos"})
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
    @Operation(summary = "Obtener Datos por id", description = "Devuelve el dato por el parámetro id.",
            tags={"Datos"})
    @GetMapping("/{id}")
    public Optional<DatosDTO> obtenerPorId(@PathVariable Long id) {
        return datosService.buscarPorId(id);
    }

    //endpoint GET para buscar por documento
    @Operation(summary = "Obtener Datos por documento", description = "Devuelve una lista de datos de los pacientes de referencia filtrados por documento.",
            tags={"Datos"})
    @GetMapping("/por-documento")
    public ResponseEntity<List<DatosDTO>> buscarPorDocumento(@Valid @RequestBody FiltroDocumentoRequest filtro) {
        List<DatosDTO> resultado = datosService.buscarPorDocumento(filtro.getDocumento());
        return ResponseEntity.ok(resultado);
    }

    // Crear nuevo
    @Operation(summary = "Crear Datos", description = "Permite crear un nuevo dato.",
            tags={"Datos"})
    @PostMapping
    public DatosDTO crear(@RequestBody DatosDTO datos) {
        return datosService.guardar(datos);
    }

    // Actualizar
    @Operation(summary = "Actualizar Datos por id", description = "Actualiza los datos por el parámetro id.",
            tags={"Datos"})
    @PutMapping("/{id}")
    public DatosDTO actualizar(@PathVariable Long id, @RequestBody DatosDTO datos) {
        datos.setId(id);
        return datosService.guardar(datos);
    }

    // Eliminar
//    @DeleteMapping("/{id}")
//    public void eliminar(@PathVariable Long id) {
//        datosService.eliminar(id);
//    }
}
