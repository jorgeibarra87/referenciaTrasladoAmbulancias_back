package husj.referencia.service.impl;

import husj.referencia.model.dto.request.TrasladoRequestDTO;
import husj.referencia.model.dto.response.TrasladoResponseDTO;
import husj.referencia.model.entity.Traslado;
import husj.referencia.model.entity.catalogo.ArchivoCat;
import husj.referencia.model.entity.catalogo.AuxiliarAmbulanciaCat;
import husj.referencia.model.entity.catalogo.AuxiliarReferenciaCat;
import husj.referencia.model.entity.catalogo.TipoTrasladoCat;
import husj.referencia.repository.*;
import husj.referencia.service.TrasladoService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TrasladoServiceImpl implements TrasladoService {

    private final TrasladoRepository trasladoRepository;
    private final TipoTrasladoCatRepository tipoTrasladoCatRepository;
    private final ArchivoCatRepository archivoCatRepository;
    private final AuxiliarReferenciaCatRepository auxiliarReferenciaCatRepository;
    private final AuxiliarAmbulanciaCatRepository auxiliarAmbulanciaCatRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public TrasladoResponseDTO crear(TrasladoRequestDTO request) {
        Traslado entity = new Traslado();
        entity.setFechaTraslado(request.getFechaTraslado());
        entity.setNomPaciente(request.getNomPaciente());
        entity.setDocumento(request.getDocumento());
        entity.setIngreso(request.getIngreso());
        entity.setEps(request.getEps());
        entity.setTipoTraslado(buscarTipoTraslado(request.getTipoTraslado()));
        entity.setServicio(request.getServicio());
        entity.setDestino(request.getDestino());
        entity.setCiudad(request.getCiudad());
        entity.setAutorizacion(request.getAutorizacion());
        entity.setAuxiliarReferencia(buscarAuxiliarReferencia(request.getAuxiliarReferencia()));
        entity.setAuxiliarAmbulancia(buscarAuxiliarAmbulancia(request.getAuxiliarAmbulancia()));
        entity.setMedicamentos(request.getMedicamentos());
        entity.setArchivo(buscarArchivo(request.getArchivo()));
        entity.setObservaciones(request.getObservaciones());
        if (request.getEstado() == null || request.getEstado().isEmpty()) {
            entity.setEstado("PENDIENTE");
        } else {
            entity.setEstado(request.getEstado());
        }
        if (entity.getIngreso() != null && entity.getIngreso().equals("SIN INGRESO")) {
            entity.setIngreso(null);
        }
        Traslado guardado = trasladoRepository.save(entity);
        return mapearARespuesta(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public TrasladoResponseDTO obtenerPorId(Long id) {
        Traslado entity = trasladoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Traslado no encontrado con id: " + id));
        return mapearARespuesta(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TrasladoResponseDTO> listarTodos() {
        return trasladoRepository.findAll().stream()
                .map(this::mapearARespuesta)
                .toList();
    }

    @Override
    public TrasladoResponseDTO actualizar(Long id, TrasladoRequestDTO request) {
        Traslado entity = trasladoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Traslado no encontrado con id: " + id));

        entity.setFechaTraslado(request.getFechaTraslado());
        entity.setNomPaciente(request.getNomPaciente());
        entity.setDocumento(request.getDocumento());
        entity.setIngreso(request.getIngreso());
        entity.setEps(request.getEps());
        entity.setTipoTraslado(buscarTipoTraslado(request.getTipoTraslado()));
        entity.setServicio(request.getServicio());
        entity.setDestino(request.getDestino());
        entity.setCiudad(request.getCiudad());
        entity.setAutorizacion(request.getAutorizacion());
        entity.setAuxiliarReferencia(buscarAuxiliarReferencia(request.getAuxiliarReferencia()));
        entity.setAuxiliarAmbulancia(buscarAuxiliarAmbulancia(request.getAuxiliarAmbulancia()));
        entity.setMedicamentos(request.getMedicamentos());
        entity.setArchivo(buscarArchivo(request.getArchivo()));
        entity.setObservaciones(request.getObservaciones());
        entity.setEstado(request.getEstado());

        if (entity.getIngreso() != null && entity.getIngreso().equals("SIN INGRESO")) {
            entity.setIngreso(null);
        }
        Traslado actualizado = trasladoRepository.save(entity);
        return mapearARespuesta(actualizado);
    }

    @Override
    public TrasladoResponseDTO cambiarEstado(Long id, String estado) {
        Traslado entity = trasladoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Traslado no encontrado con id: " + id));
        entity.setEstado(estado);
        return mapearARespuesta(trasladoRepository.save(entity));
    }

    @Override
    public void eliminar(Long id) {
        if (!trasladoRepository.existsById(id)) {
            throw new EntityNotFoundException("Traslado no encontrado con id: " + id);
        }
        trasladoRepository.deleteById(id);
    }

    private TrasladoResponseDTO mapearARespuesta(Traslado entity) {
        TrasladoResponseDTO dto = modelMapper.map(entity, TrasladoResponseDTO.class);
        dto.setTipoTraslado(entity.getTipoTraslado() != null ? entity.getTipoTraslado().getCodigo() : null);
        dto.setArchivo(entity.getArchivo() != null ? entity.getArchivo().getCodigo() : null);
        dto.setAuxiliarReferencia(entity.getAuxiliarReferencia() != null ? entity.getAuxiliarReferencia().getNombre() : null);
        dto.setAuxiliarAmbulancia(entity.getAuxiliarAmbulancia() != null ? entity.getAuxiliarAmbulancia().getNombre() : null);
        return dto;
    }

    private TipoTrasladoCat buscarTipoTraslado(String codigo) {
        if (codigo == null || codigo.isEmpty()) return null;
        return tipoTrasladoCatRepository.findByCodigo(codigo)
                .orElseThrow(() -> new IllegalArgumentException("Tipo de traslado inválido: " + codigo));
    }

    private ArchivoCat buscarArchivo(String codigo) {
        if (codigo == null || codigo.isEmpty()) return null;
        return archivoCatRepository.findByCodigo(codigo)
                .orElseThrow(() -> new IllegalArgumentException("Archivo inválido: " + codigo));
    }

    private AuxiliarReferenciaCat buscarAuxiliarReferencia(String nombre) {
        if (nombre == null || nombre.isEmpty()) return null;
        return auxiliarReferenciaCatRepository.findByNombre(nombre)
                .orElseThrow(() -> new IllegalArgumentException("Auxiliar de referencia inválido: " + nombre));
    }

    private AuxiliarAmbulanciaCat buscarAuxiliarAmbulancia(String nombre) {
        if (nombre == null || nombre.isEmpty()) return null;
        return auxiliarAmbulanciaCatRepository.findByNombre(nombre)
                .orElseThrow(() -> new IllegalArgumentException("Auxiliar de ambulancia inválido: " + nombre));
    }
}
