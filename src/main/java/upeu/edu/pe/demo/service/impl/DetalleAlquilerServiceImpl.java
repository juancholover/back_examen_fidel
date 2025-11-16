package upeu.edu.pe.demo.service.impl;

import org.springframework.stereotype.Service;
import java.util.List;
import upeu.edu.pe.demo.entity.DetalleAlquiler;
import upeu.edu.pe.demo.repository.DetalleAlquilerRepository;
import upeu.edu.pe.demo.service.DetalleAlquilerService;

@Service
public class DetalleAlquilerServiceImpl implements DetalleAlquilerService {

    private final DetalleAlquilerRepository detalleRepository;

    public DetalleAlquilerServiceImpl(DetalleAlquilerRepository detalleRepository) {
        this.detalleRepository = detalleRepository;
    }

    @Override
    public DetalleAlquiler save(DetalleAlquiler d) { return detalleRepository.save(d); }

    @Override
    public List<DetalleAlquiler> findAll() { return detalleRepository.findAll(); }

    @Override
    public DetalleAlquiler findById(Long id) { return detalleRepository.findById(id).orElse(null); }

    @Override
    public void deleteById(Long id) { detalleRepository.deleteById(id); }
}
