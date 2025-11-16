package upeu.edu.pe.demo.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "TITULO")
public class Titulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_TITULO")
    private Long id;

    @Column(name = "DENOMINACION_TITULO")
    private String denominacion;

    @Column(name = "ANIO")
    private Integer anio;

    @Column(name = "TEMA")
    private String tema;

    @Column(name = "PRODUCTORA")
    private String productora;

    @Column(name = "DIRECTOR")
    private String director;

    @Column(name = "IDIOMA")
    private String idioma;

    @Column(name = "CALIFICACION")
    private String calificacion;

    @Column(name = "ESTADO_TITULO")
    private String estadoTitulo;

    @OneToMany(mappedBy = "titulo", cascade = CascadeType.ALL)
    private List<CD> cds;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDenominacion() { return denominacion; }
    public void setDenominacion(String denominacion) { this.denominacion = denominacion; }
    public Integer getAnio() { return anio; }
    public void setAnio(Integer anio) { this.anio = anio; }
    public String getTema() { return tema; }
    public void setTema(String tema) { this.tema = tema; }
    public String getProductora() { return productora; }
    public void setProductora(String productora) { this.productora = productora; }
    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }
    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }
    public String getCalificacion() { return calificacion; }
    public void setCalificacion(String calificacion) { this.calificacion = calificacion; }
    public String getEstadoTitulo() { return estadoTitulo; }
    public void setEstadoTitulo(String estadoTitulo) { this.estadoTitulo = estadoTitulo; }
    public List<CD> getCds() { return cds; }
    public void setCds(List<CD> cds) { this.cds = cds; }
}
