package upeu.edu.pe.demo.service.impl;

import org.springframework.stereotype.Service;
import java.util.List;
import upeu.edu.pe.demo.entity.Alquiler;
import upeu.edu.pe.demo.repository.AlquilerRepository;
import upeu.edu.pe.demo.service.AlquilerService;

@Service
public class AlquilerServiceImpl implements AlquilerService {

    private final AlquilerRepository alquilerRepository;

    public AlquilerServiceImpl(AlquilerRepository alquilerRepository) {
        this.alquilerRepository = alquilerRepository;
    }

    @Override
    public Alquiler save(Alquiler a) { return alquilerRepository.save(a); }

    @Override
    public List<Alquiler> findAll() { return alquilerRepository.findAll(); }

    @Override
    public Alquiler findById(Long id) { return alquilerRepository.findById(id).orElse(null); }

    @Override
    public void deleteById(Long id) { alquilerRepository.deleteById(id); }
}
