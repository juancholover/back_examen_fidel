package upeu.edu.pe.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "SANCION")
public class Sancion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_SANCION")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_CLIENTE")
    private Cliente cliente;

    @Column(name = "TIPO_SANCION")
    private String tipoSancion;

    @Column(name = "NRO_DIAS_SANCION")
    private Integer nroDiasSancion;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public String getTipoSancion() { return tipoSancion; }
    public void setTipoSancion(String tipoSancion) { this.tipoSancion = tipoSancion; }
    public Integer getNroDiasSancion() { return nroDiasSancion; }
    public void setNroDiasSancion(Integer nroDiasSancion) { this.nroDiasSancion = nroDiasSancion; }
}
