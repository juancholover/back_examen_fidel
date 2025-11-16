package upeu.edu.pe.demo.service.impl;

import org.springframework.stereotype.Service;
import java.util.List;
import upeu.edu.pe.demo.entity.Cliente;
import upeu.edu.pe.demo.repository.ClienteRepository;
import upeu.edu.pe.demo.service.ClienteService;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public Cliente save(Cliente c) { return clienteRepository.save(c); }

    @Override
    public List<Cliente> findAll() { return clienteRepository.findAll(); }

    @Override
    public Cliente findById(Long id) { return clienteRepository.findById(id).orElse(null); }

    @Override
    public void deleteById(Long id) { clienteRepository.deleteById(id); }
}
