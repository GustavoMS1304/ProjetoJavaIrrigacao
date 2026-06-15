package br.com.unicesumar.irrigacao.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Classe CamadaSolo (SoilLayer no diagrama UML do artigo).
 *
 * Armazena dados especificos de cada camada (saturacao, capacidade de campo,
 * ponto de murcha permanente, profundidade e umidade atual) e calcula a
 * agua disponivel para a planta naquela camada.
 *
 * Relacionamento: muitas camadas pertencem a um perfil de solo.
 */
@Entity
@Table(name = "camada_solo")
public class CamadaSolo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double saturacao;

    @Column(name = "capacidade_campo")
    private Double capacidadeCampo;

    @Column(name = "ponto_murcha")
    private Double pontoMurcha;

    /** Profundidade da camada (mm). */
    private Double profundidade;

    @Column(name = "umidade_atual")
    private Double umidadeAtual;

    @ManyToOne
    @JoinColumn(name = "perfil_solo_id")
    private PerfilSolo perfilSolo;

    public CamadaSolo() {
        // Construtor vazio exigido pela JPA.
    }

    public CamadaSolo(Double saturacao, Double capacidadeCampo, Double pontoMurcha,
                      Double profundidade, Double umidadeAtual) {
        this.saturacao = saturacao;
        this.capacidadeCampo = capacidadeCampo;
        this.pontoMurcha = pontoMurcha;
        this.profundidade = profundidade;
        this.umidadeAtual = umidadeAtual;
    }

    /**
     * Calcula a agua disponivel na camada (mm).
     * Considera a umidade atual acima do ponto de murcha permanente,
     * limitada pela profundidade da camada.
     */
    public double calcularAguaDisponivel() {
        double umidade = umidadeAtual != null ? umidadeAtual : 0.0;
        double murcha = pontoMurcha != null ? pontoMurcha : 0.0;
        double prof = profundidade != null ? profundidade : 0.0;
        double disponivel = (umidade - murcha) * prof;
        return Math.max(0.0, disponivel);
    }

    public Long getId() {
        return id;
    }

    public Double getSaturacao() {
        return saturacao;
    }

    public void setSaturacao(Double saturacao) {
        this.saturacao = saturacao;
    }

    public Double getCapacidadeCampo() {
        return capacidadeCampo;
    }

    public void setCapacidadeCampo(Double capacidadeCampo) {
        this.capacidadeCampo = capacidadeCampo;
    }

    public Double getPontoMurcha() {
        return pontoMurcha;
    }

    public void setPontoMurcha(Double pontoMurcha) {
        this.pontoMurcha = pontoMurcha;
    }

    public Double getProfundidade() {
        return profundidade;
    }

    public void setProfundidade(Double profundidade) {
        this.profundidade = profundidade;
    }

    public Double getUmidadeAtual() {
        return umidadeAtual;
    }

    public void setUmidadeAtual(Double umidadeAtual) {
        this.umidadeAtual = umidadeAtual;
    }

    public PerfilSolo getPerfilSolo() {
        return perfilSolo;
    }

    public void setPerfilSolo(PerfilSolo perfilSolo) {
        this.perfilSolo = perfilSolo;
    }

    @Override
    public String toString() {
        return String.format("CamadaSolo{id=%d, prof=%.0f mm, aguaDisponivel=%.2f mm}",
                id, profundidade != null ? profundidade : 0.0, calcularAguaDisponivel());
    }
}
