package br.com.unicesumar.irrigacao.modelo;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * Classe Celula (Cell no diagrama UML do artigo).
 *
 * E a unidade central do sistema: representa uma superficie uniforme de solo
 * sobre a qual a simulacao e executada. Conecta o perfil de solo, o clima e
 * a planta.
 */
@Entity
@Table(name = "celula")
public class Celula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    /** Lamina de irrigacao aplicada (mm). */
    private Double irrigacao;

    @Column(name = "numero_curva_scs")
    private Double numeroCurvaScs;

    @Column(name = "albedo_superficie")
    private Double albedoSuperficie;

    // a celula tem um perfil de solo (composicao -> cascade ALL).
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "perfil_solo_id")
    private PerfilSolo perfilSolo;

    // a celula usa dados de um clima.
    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "clima_id")
    private Clima clima;

    // uma planta cresce na celula.
    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "planta_id")
    private Planta planta;

    public Celula() {
        // Construtor vazio exigido pela JPA.
    }

    public Celula(String nome, Double irrigacao, Double numeroCurvaScs, Double albedoSuperficie) {
        this.nome = nome;
        this.irrigacao = irrigacao;
        this.numeroCurvaScs = numeroCurvaScs;
        this.albedoSuperficie = albedoSuperficie;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getIrrigacao() {
        return irrigacao;
    }

    public void setIrrigacao(Double irrigacao) {
        this.irrigacao = irrigacao;
    }

    public Double getNumeroCurvaScs() {
        return numeroCurvaScs;
    }

    public void setNumeroCurvaScs(Double numeroCurvaScs) {
        this.numeroCurvaScs = numeroCurvaScs;
    }

    public Double getAlbedoSuperficie() {
        return albedoSuperficie;
    }

    public void setAlbedoSuperficie(Double albedoSuperficie) {
        this.albedoSuperficie = albedoSuperficie;
    }

    public PerfilSolo getPerfilSolo() {
        return perfilSolo;
    }

    public void setPerfilSolo(PerfilSolo perfilSolo) {
        this.perfilSolo = perfilSolo;
    }

    public Clima getClima() {
        return clima;
    }

    public void setClima(Clima clima) {
        this.clima = clima;
    }

    public Planta getPlanta() {
        return planta;
    }

    public void setPlanta(Planta planta) {
        this.planta = planta;
    }

    @Override
    public String toString() {
        return String.format("Celula{id=%d, nome='%s', irrigacao=%.1f mm}",
                id, nome, irrigacao != null ? irrigacao : 0.0);
    }
}
