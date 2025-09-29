package husj.referencia.controller;

import husj.referencia.model.dto.request.DatosReqDTO;
import husj.referencia.model.dto.FiltroDocumentoRequest;
import husj.referencia.model.dto.FiltroFechaRequest;
import husj.referencia.model.dto.response.DatosResDTO;
import husj.referencia.service.DatosService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Tag(name = "Datos", description = "Operaciones para realizar consultas de información de pacientes de referencia")
@SecurityRequirement(name = "Bearer Authentication")
@AllArgsConstructor
@RestController
@RequestMapping("/datos")
public class DatosController {

    private final DatosService datosService;

    // Listar con paginación manual
    @Operation(summary = "Obtener Datos paginados", description = "Devuelve una lista de datos de los pacientes de referencia paginados en los parámetros se pasa la pagina y el tamaño) .",
            tags={"Datos"})
    @GetMapping
    public Page<DatosResDTO> listar(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return datosService.listarDatos(page, size);
    }
    // endpoint para filtrar por rango de fechas
    @Operation(
            summary = "Obtener Datos filtrados",
            description = "Devuelve una lista de datos de los pacientes de referencia filtrados en un rango de fechas.",
            tags = {"Datos"}
    )
    @GetMapping("/filtro-fecha")
    public ResponseEntity<List<DatosResDTO>> filtrarPorFecha(
            @RequestParam LocalDateTime fechaInicio,
            @RequestParam LocalDateTime fechaFin) {

        if (fechaInicio.isAfter(fechaFin)) {
            return ResponseEntity.badRequest().build();
        }

        List<DatosResDTO> resultado = datosService.listarDatosPorRangoFecha(fechaInicio, fechaFin);
        return ResponseEntity.ok(resultado);
    }

    // Buscar por ID
    @Operation(
            summary = "Obtener Datos por id",
            description = "Devuelve el dato por el parámetro id.",
            tags = {"Datos"}
    )
    @GetMapping("/{id}")
    public ResponseEntity<DatosResDTO> obtenerPorId(@PathVariable Long id) {
        return datosService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //endpoint GET para buscar por documento
    @Operation(
            summary = "Obtener Datos por documento",
            description = "Devuelve una lista de datos de los pacientes de referencia filtrados por documento.",
            tags = {"Datos"}
    )
    @GetMapping("/por-documento")
    public ResponseEntity<List<DatosResDTO>> buscarPorDocumento(
            @RequestParam("documento") String documento) {

        List<DatosResDTO> resultado = datosService.buscarPorDocumento(documento);
        return ResponseEntity.ok(resultado);
    }

    @Operation(summary = "Crear Datos", description = "Permite crear un nuevo dato.",            tags={"Datos"})
    @PostMapping
    public DatosReqDTO crear(@RequestBody DatosReqDTO datos) {
        return datosService.guardar(datos);
    }
}
