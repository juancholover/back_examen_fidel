package upeu.edu.pe.demo.service;

import java.util.List;
import upeu.edu.pe.demo.entity.CD;

public interface CDService {
    CD save(CD c);
    List<CD> findAll();
    CD findById(Long id);
    void deleteById(Long id);
}
