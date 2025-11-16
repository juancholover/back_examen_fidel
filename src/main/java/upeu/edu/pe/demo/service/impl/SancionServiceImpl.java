package upeu.edu.pe.demo.service.impl;

import org.springframework.stereotype.Service;
import java.util.List;
import upeu.edu.pe.demo.entity.Sancion;
import upeu.edu.pe.demo.repository.SancionRepository;
import upeu.edu.pe.demo.service.SancionService;

@Service
public class SancionServiceImpl implements SancionService {

    private final SancionRepository sancionRepository;

    public SancionServiceImpl(SancionRepository sancionRepository) {
        this.sancionRepository = sancionRepository;
    }

    @Override
    public Sancion save(Sancion s) { return sancionRepository.save(s); }

    @Override
    public List<Sancion> findAll() { return sancionRepository.findAll(); }

    @Override
    public Sancion findById(Long id) { return sancionRepository.findById(id).orElse(null); }

    @Override
    public void deleteById(Long id) { sancionRepository.deleteById(id); }
}
