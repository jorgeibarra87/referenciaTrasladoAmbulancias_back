package husj.referencia.controller;

import husj.referencia.model.dto.CatalogoOption;
import husj.referencia.repository.ArchivoCatRepository;
import husj.referencia.repository.AuxiliarAmbulanciaCatRepository;
import husj.referencia.repository.AuxiliarReferenciaCatRepository;
import husj.referencia.repository.TipoTrasladoCatRepository;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/catalogos")
@RequiredArgsConstructor
public class CatalogoController {

    private final TipoTrasladoCatRepository tipoTrasladoCatRepository;
    private final ArchivoCatRepository archivoCatRepository;
    private final AuxiliarReferenciaCatRepository auxiliarReferenciaCatRepository;
    private final AuxiliarAmbulanciaCatRepository auxiliarAmbulanciaCatRepository;

    @Operation(summary = "Lista tipos de traslado",
            description = "Retorna el catálogo de tipos de traslado disponibles.",
            tags = {"Catálogos"})
    @GetMapping("/tipos-traslado")
    public ResponseEntity<List<CatalogoOption>> listarTiposTraslado() {
        return ResponseEntity.ok(
                tipoTrasladoCatRepository.findAll().stream()
                        .map(e -> new CatalogoOption(e.getId(), e.getCodigo(), e.getNombre()))
                        .toList()
        );
    }

    @Operation(summary = "Lista tipos de archivo",
            description = "Retorna el catálogo de archivos disponibles.",
            tags = {"Catálogos"})
    @GetMapping("/archivos")
    public ResponseEntity<List<CatalogoOption>> listarArchivos() {
        return ResponseEntity.ok(
                archivoCatRepository.findAll().stream()
                        .map(e -> new CatalogoOption(e.getId(), e.getCodigo(), e.getNombre()))
                        .toList()
        );
    }

    @Operation(summary = "Lista auxiliares de referencia",
            description = "Retorna el catálogo de auxiliares de referencia disponibles.",
            tags = {"Catálogos"})
    @GetMapping("/auxiliares-referencia")
    public ResponseEntity<List<CatalogoOption>> listarAuxiliaresReferencia() {
        return ResponseEntity.ok(
                auxiliarReferenciaCatRepository.findAll().stream()
                        .map(e -> new CatalogoOption(e.getId(), null, e.getNombre()))
                        .toList()
        );
    }

    @Operation(summary = "Lista auxiliares de ambulancia",
            description = "Retorna el catálogo de auxiliares de ambulancia disponibles.",
            tags = {"Catálogos"})
    @GetMapping("/auxiliares-ambulancia")
    public ResponseEntity<List<CatalogoOption>> listarAuxiliaresAmbulancia() {
        return ResponseEntity.ok(
                auxiliarAmbulanciaCatRepository.findAll().stream()
                        .map(e -> new CatalogoOption(e.getId(), null, e.getNombre()))
                        .toList()
        );
    }
}
