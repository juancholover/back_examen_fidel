package upeu.edu.pe.demo.service;

import java.util.List;

import upeu.edu.pe.demo.entity.Sancion;

public interface SancionService {
    Sancion save(Sancion s);
    List<Sancion> findAll();
    Sancion findById(Long id);
    void deleteById(Long id);
}
