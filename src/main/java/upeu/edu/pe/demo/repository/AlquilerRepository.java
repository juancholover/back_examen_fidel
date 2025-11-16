package upeu.edu.pe.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import upeu.edu.pe.demo.entity.Alquiler;

@Repository
public interface AlquilerRepository extends JpaRepository<Alquiler, Long> {
}
