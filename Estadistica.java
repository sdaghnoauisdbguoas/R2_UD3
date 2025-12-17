package Package.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ESTADISTICA")
public class Estadistica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "VICTORIAS")
    private Integer victorias;

    @Column(name = "DERROTAS")
    private Integer derrotas;

    @ManyToOne
    @JoinColumn(name = "PELEADOR_ID")
    private Peleador peleador;

    public Estadistica() {}
    public Estadistica(Integer victorias, Integer derrotas) {
        this.victorias = victorias;
        this.derrotas = derrotas;
    }

    public Long getId() { return id; }
    
    public Integer getVictorias() { return victorias; }
    public void setVictorias(int victorias) { this.victorias = victorias; }
    
    public Integer getDerrotas() { return derrotas; }
    public void setDerrotas(int derrotas) { this.derrotas = derrotas; }
    
    public Peleador getPeleador() { return peleador; }
    public void setPeleador(Peleador peleador) { this.peleador = peleador; }

    @Override
    public String toString() {
        return "Estadistica [id=" + id + ", victorias=" + victorias + ", derrotas=" + derrotas + "]";
    }
}
