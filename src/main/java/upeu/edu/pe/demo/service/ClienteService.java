package upeu.edu.pe.demo.service;

import java.util.List;

import upeu.edu.pe.demo.entity.Cliente;

public interface ClienteService {
    Cliente save(Cliente c);
    List<Cliente> findAll();
    Cliente findById(Long id);
    void deleteById(Long id);
}
