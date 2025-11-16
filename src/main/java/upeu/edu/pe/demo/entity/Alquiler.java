package upeu.edu.pe.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "ALQUILER")
public class Alquiler {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_ALQUILER")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_CLIENTE")
    private Cliente cliente;

    @Column(name = "FECHA_ALQUILER")
    private LocalDate fechaAlquiler;

    @Column(name = "VALOR_ALQUILER")
    private Double valorAlquiler;

    @OneToMany(mappedBy = "alquiler", cascade = CascadeType.ALL)
    private List<DetalleAlquiler> detalles;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public LocalDate getFechaAlquiler() { return fechaAlquiler; }
    public void setFechaAlquiler(LocalDate fechaAlquiler) { this.fechaAlquiler = fechaAlquiler; }
    public Double getValorAlquiler() { return valorAlquiler; }
    public void setValorAlquiler(Double valorAlquiler) { this.valorAlquiler = valorAlquiler; }
    public List<DetalleAlquiler> getDetalles() { return detalles; }
    public void setDetalles(List<DetalleAlquiler> detalles) { this.detalles = detalles; }
}
