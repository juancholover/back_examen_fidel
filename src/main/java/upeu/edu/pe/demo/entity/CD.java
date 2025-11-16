package upeu.edu.pe.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "CD")
public class CD {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_CD")
    private Long id;

    @Column(name = "NRO_CD")
    private String nroCd;

    @Column(name = "CONDICION")
    private String condicion;

    @Column(name = "UBICACION")
    private String ubicacion;

    @Column(name = "ESTADO")
    private String estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_TITULO")
    private Titulo titulo;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNroCd() { return nroCd; }
    public void setNroCd(String nroCd) { this.nroCd = nroCd; }
    public String getCondicion() { return condicion; }
    public void setCondicion(String condicion) { this.condicion = condicion; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Titulo getTitulo() { return titulo; }
    public void setTitulo(Titulo titulo) { this.titulo = titulo; }
}
