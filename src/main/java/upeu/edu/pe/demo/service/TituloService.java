package upeu.edu.pe.demo.service;

import java.util.List;

import upeu.edu.pe.demo.entity.Titulo;

public interface TituloService {
    Titulo save(Titulo t);
    List<Titulo> findAll();
    Titulo findById(Long id);
    void deleteById(Long id);
}
