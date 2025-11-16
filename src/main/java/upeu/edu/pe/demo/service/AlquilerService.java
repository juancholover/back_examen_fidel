package upeu.edu.pe.demo.service;

import java.util.List;

import upeu.edu.pe.demo.entity.Alquiler;

public interface AlquilerService {
    Alquiler save(Alquiler a);
    List<Alquiler> findAll();
    Alquiler findById(Long id);
    void deleteById(Long id);
}
