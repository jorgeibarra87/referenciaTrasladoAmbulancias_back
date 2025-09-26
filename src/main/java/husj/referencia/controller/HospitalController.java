package husj.referencia.controller;

import husj.referencia.model.dto.HospitalDTO;
import husj.referencia.service.HospitalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@SecurityRequirement(name = "Bearer Authentication")
@RestController
@RequestMapping("/hospitales")
@Tag(name = "Hospitales", description = "Operaciones para realizar consultas de información de hospitales en referencia")
public class HospitalController {
    private final HospitalService hospitalService;

    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    // Listar con paginación manual
    @Operation(summary = "Obtener Datos paginados", description = "Devuelve una lista de datos de los Hospitales de referencia paginados en los parámetros se pasa la pagina y el tamaño) .",
            tags={"Hospitales"})
    @GetMapping
    public Page<HospitalDTO> listar(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return hospitalService.ListarHospital(page, size);
    }

    // Buscar por ID
    @Operation(summary = "Obtener Datos por id", description = "Devuelve el Hospital por el parámetro id.",
            tags={"Hospitales"})
    @GetMapping("/{id}")
    public Optional<HospitalDTO> obtenerPorId(@PathVariable Long id) {
        return hospitalService.buscarPorId(id);
    }

    // Crear nuevo
    @Operation(summary = "Crear Hospital", description = "Permite crear un nuevo Hospital.",
            tags={"Hospitales"})
    @PostMapping
    public HospitalDTO crear(@RequestBody HospitalDTO hospital) {
        return hospitalService.guardar(hospital);
    }

    // Actualizar
    @Operation(summary = "Actualizar Hospital por id", description = "Actualiza los Hospitales por el parámetro id.",
            tags={"Hospitales"})
    @PutMapping("/{id}")
    public HospitalDTO actualizar(@PathVariable Long id, @RequestBody HospitalDTO hospital) {
        hospital.setId(id);
        return hospitalService.guardar(hospital);
    }

    // Eliminar
//    @DeleteMapping("/{id}")
//    public void eliminar(@PathVariable Long id) {
//        hospitalService.eliminar(id);
//    }
}
