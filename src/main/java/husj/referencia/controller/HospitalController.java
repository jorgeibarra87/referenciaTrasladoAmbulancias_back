package husj.referencia.controller;

import husj.referencia.model.dto.HospitalDTO;
import husj.referencia.service.HospitalService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/hospitales")
public class HospitalController {
    private final HospitalService hospitalService;

    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    // Listar con paginación manual
    @GetMapping
    public Page<HospitalDTO> listar(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return hospitalService.ListarHospital(page, size);
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public Optional<HospitalDTO> obtenerPorId(@PathVariable Long id) {
        return hospitalService.buscarPorId(id);
    }

    // Crear nuevo
    @PostMapping
    public HospitalDTO crear(@RequestBody HospitalDTO hospital) {
        return hospitalService.guardar(hospital);
    }

    // Actualizar
    @PutMapping("/{id}")
    public HospitalDTO actualizar(@PathVariable Long id, @RequestBody HospitalDTO hospital) {
        hospital.setId(id);
        return hospitalService.guardar(hospital);
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        hospitalService.eliminar(id);
    }
}
