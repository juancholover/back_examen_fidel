package upeu.edu.pe.demo.service.impl;

import org.springframework.stereotype.Service;
import java.util.List;
import upeu.edu.pe.demo.entity.CD;
import upeu.edu.pe.demo.repository.CDRepository;
import upeu.edu.pe.demo.service.CDService;

@Service
public class CDServiceImpl implements CDService {

    private final CDRepository cdRepository;

    public CDServiceImpl(CDRepository cdRepository) {
        this.cdRepository = cdRepository;
    }

    @Override
    public CD save(CD c) { return cdRepository.save(c); }

    @Override
    public List<CD> findAll() { return cdRepository.findAll(); }

    @Override
    public CD findById(Long id) { return cdRepository.findById(id).orElse(null); }

    @Override
    public void deleteById(Long id) { cdRepository.deleteById(id); }
}
