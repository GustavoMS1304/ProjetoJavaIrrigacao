package br.com.unicesumar.irrigacao.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Classe Planta (Plant no diagrama UML do artigo).
 *
 * Guarda dados da cultura usados no calculo da evapotranspiracao real,
 * como o coeficiente de cultura (Kc) e o indice de area foliar (IAF).
 */
@Entity
@Table(name = "planta")
public class Planta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cultura;

    @Column(name = "indice_area_foliar")
    private Double indiceAreaFoliar;

    @Column(name = "coeficiente_cultura")
    private Double coeficienteCultura;

    public Planta() {
        // Construtor vazio exigido pela JPA.
    }

    public Planta(String cultura, Double indiceAreaFoliar, Double coeficienteCultura) {
        this.cultura = cultura;
        this.indiceAreaFoliar = indiceAreaFoliar;
        this.coeficienteCultura = coeficienteCultura;
    }

    public Long getId() {
        return id;
    }

    public String getCultura() {
        return cultura;
    }

    public void setCultura(String cultura) {
        this.cultura = cultura;
    }

    public Double getIndiceAreaFoliar() {
        return indiceAreaFoliar;
    }

    public void setIndiceAreaFoliar(Double indiceAreaFoliar) {
        this.indiceAreaFoliar = indiceAreaFoliar;
    }

    public Double getCoeficienteCultura() {
        return coeficienteCultura;
    }

    public void setCoeficienteCultura(Double coeficienteCultura) {
        this.coeficienteCultura = coeficienteCultura;
    }

    @Override
    public String toString() {
        return String.format("Planta{id=%d, cultura='%s', Kc=%.2f, IAF=%.2f}",
                id, cultura,
                coeficienteCultura != null ? coeficienteCultura : 0.0,
                indiceAreaFoliar != null ? indiceAreaFoliar : 0.0);
    }
}
