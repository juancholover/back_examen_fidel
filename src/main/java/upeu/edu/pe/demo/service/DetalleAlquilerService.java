package upeu.edu.pe.demo.service;

import java.util.List;

import upeu.edu.pe.demo.entity.DetalleAlquiler;

public interface DetalleAlquilerService {
    DetalleAlquiler save(DetalleAlquiler d);
    List<DetalleAlquiler> findAll();
    DetalleAlquiler findById(Long id);
    void deleteById(Long id);
}
