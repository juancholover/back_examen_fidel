package upeu.edu.pe.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import upeu.edu.pe.demo.entity.Titulo;

@Repository
public interface TituloRepository extends JpaRepository<Titulo, Long> {
}
