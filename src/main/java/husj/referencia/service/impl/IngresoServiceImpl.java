package husj.referencia.service.impl;

import husj.referencia.model.dto.IngresoDTO;
import husj.referencia.model.entity.Ingreso;
import husj.referencia.repository.IngresoRepository;
import husj.referencia.service.IngresoService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class IngresoServiceImpl implements IngresoService {
    private final IngresoRepository ingresoRepository;
    private final ModelMapper modelMapper;

    @Autowired
    public IngresoServiceImpl(IngresoRepository ingresoRepository,
                              ModelMapper modelMapper){

        this.ingresoRepository = ingresoRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public Page<IngresoDTO> ListarIngreso(int page, int size) {
        Pageable pageable = PageRequest.of(page,size);
        return ingresoRepository.findAll(pageable)
                .map(ingreso -> modelMapper.map(ingreso, IngresoDTO.class));
    }

    @Override
    public Optional<IngresoDTO> buscarPorId(Long id) {
        return Optional.empty();
    }

    @Override
    public IngresoDTO guardar(IngresoDTO ingreso) {
        return null;
    }

    @Override
    public void eliminar(Long id) {

    }
}
