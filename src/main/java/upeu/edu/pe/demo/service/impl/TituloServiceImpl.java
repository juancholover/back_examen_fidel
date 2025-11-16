package upeu.edu.pe.demo.service.impl;

import org.springframework.stereotype.Service;
import java.util.List;
import upeu.edu.pe.demo.entity.Titulo;
import upeu.edu.pe.demo.repository.TituloRepository;
import upeu.edu.pe.demo.service.TituloService;

@Service
public class TituloServiceImpl implements TituloService {

    private final TituloRepository tituloRepository;

    public TituloServiceImpl(TituloRepository tituloRepository) {
        this.tituloRepository = tituloRepository;
    }

    @Override
    public Titulo save(Titulo t) { return tituloRepository.save(t); }

    @Override
    public List<Titulo> findAll() { return tituloRepository.findAll(); }

    @Override
    public Titulo findById(Long id) { return tituloRepository.findById(id).orElse(null); }

    @Override
    public void deleteById(Long id) { tituloRepository.deleteById(id); }
}
