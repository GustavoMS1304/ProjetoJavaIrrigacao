package br.com.unicesumar.irrigacao.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Classe Clima (Weather no diagrama UML do artigo).
 *
 * Armazena os dados meteorologicos exigidos pelos modelos (chuva, radiacao solar,
 * temperaturas) e calcula a evapotranspiracao de referencia (ET0), que no artigo
 * e responsabilidade da classe de clima.
 */
@Entity
@Table(name = "clima")
public class Clima {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_estacao")
    private String nomeEstacao;

    /** Chuva (mm). */
    private Double chuva;

    @Column(name = "radiacao_solar")
    private Double radiacaoSolar;

    @Column(name = "temperatura_minima")
    private Double temperaturaMinima;

    @Column(name = "temperatura_maxima")
    private Double temperaturaMaxima;

    public Clima() {
        // Construtor vazio exigido pela JPA.
    }

    public Clima(String nomeEstacao, Double chuva, Double radiacaoSolar,
                 Double temperaturaMinima, Double temperaturaMaxima) {
        this.nomeEstacao = nomeEstacao;
        this.chuva = chuva;
        this.radiacaoSolar = radiacaoSolar;
        this.temperaturaMinima = temperaturaMinima;
        this.temperaturaMaxima = temperaturaMaxima;
    }

    /**
     * Calcula a evapotranspiracao de referencia (ET0) apenas com dados do clima.
     * Usa uma estimativa simplificada do tipo Hargreaves/Priestley-Taylor,
     * conforme descrito no artigo.
     *
     * @return ET0 estimada em mm/dia.
     */
    public double calcularEtReferencia() {
        double rad = radiacaoSolar != null ? radiacaoSolar : 0.0;
        double tMin = temperaturaMinima != null ? temperaturaMinima : 0.0;
        double tMax = temperaturaMaxima != null ? temperaturaMaxima : 0.0;
        double tMedia = (tMin + tMax) / 2.0;
        double et0 = 1.26 * (0.0023 * rad * (tMedia + 17.8));
        return Math.max(0.0, et0);
    }

    public Long getId() {
        return id;
    }

    public String getNomeEstacao() {
        return nomeEstacao;
    }

    public void setNomeEstacao(String nomeEstacao) {
        this.nomeEstacao = nomeEstacao;
    }

    public Double getChuva() {
        return chuva;
    }

    public void setChuva(Double chuva) {
        this.chuva = chuva;
    }

    public Double getRadiacaoSolar() {
        return radiacaoSolar;
    }

    public void setRadiacaoSolar(Double radiacaoSolar) {
        this.radiacaoSolar = radiacaoSolar;
    }

    public Double getTemperaturaMinima() {
        return temperaturaMinima;
    }

    public void setTemperaturaMinima(Double temperaturaMinima) {
        this.temperaturaMinima = temperaturaMinima;
    }

    public Double getTemperaturaMaxima() {
        return temperaturaMaxima;
    }

    public void setTemperaturaMaxima(Double temperaturaMaxima) {
        this.temperaturaMaxima = temperaturaMaxima;
    }

    @Override
    public String toString() {
        return String.format("Clima{id=%d, estacao='%s', chuva=%.1f mm, ET0=%.2f mm/dia}",
                id, nomeEstacao, chuva != null ? chuva : 0.0, calcularEtReferencia());
    }
}
