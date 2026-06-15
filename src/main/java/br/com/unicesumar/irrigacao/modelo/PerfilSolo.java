package br.com.unicesumar.irrigacao.modelo;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe PerfilSolo (SoilProfile no diagrama UML do artigo).
 *
 * Representa o perfil de solo como um todo. E composto por uma ou mais
 * camadas (CamadaSolo) e pode ter agua subterranea (AguaSubterranea).
 */
@Entity
@Table(name = "perfil_solo")
public class PerfilSolo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "coeficiente_drenagem")
    private Double coeficienteDrenagem;

    // composicao: um perfil e composto por varias camadas.
    @OneToMany(mappedBy = "perfilSolo",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.EAGER)
    private List<CamadaSolo> camadas = new ArrayList<>();

    // um perfil pode ter (0..1) agua subterranea.
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "agua_subterranea_id")
    private AguaSubterranea aguaSubterranea;

    public PerfilSolo() {
        // Construtor vazio exigido pela JPA.
    }

    public PerfilSolo(Double coeficienteDrenagem) {
        this.coeficienteDrenagem = coeficienteDrenagem;
    }

    /** Adiciona uma camada mantendo o relacionamento bidirecional consistente. */
    public void adicionarCamada(CamadaSolo camada) {
        camada.setPerfilSolo(this);
        this.camadas.add(camada);
    }

    /** Soma a agua disponivel de todas as camadas do perfil (mm). */
    public double calcularAguaDisponivelTotal() {
        double total = 0.0;
        for (CamadaSolo camada : camadas) {
            total += camada.calcularAguaDisponivel();
        }
        return total;
    }

    public Long getId() {
        return id;
    }

    public Double getCoeficienteDrenagem() {
        return coeficienteDrenagem;
    }

    public void setCoeficienteDrenagem(Double coeficienteDrenagem) {
        this.coeficienteDrenagem = coeficienteDrenagem;
    }

    public List<CamadaSolo> getCamadas() {
        return camadas;
    }

    public void setCamadas(List<CamadaSolo> camadas) {
        this.camadas = camadas;
    }

    public AguaSubterranea getAguaSubterranea() {
        return aguaSubterranea;
    }

    public void setAguaSubterranea(AguaSubterranea aguaSubterranea) {
        this.aguaSubterranea = aguaSubterranea;
    }

    @Override
    public String toString() {
        return String.format("PerfilSolo{id=%d, camadas=%d, aguaDisponivelTotal=%.2f mm}",
                id, camadas.size(), calcularAguaDisponivelTotal());
    }
}
