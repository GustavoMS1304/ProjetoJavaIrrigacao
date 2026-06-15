package br.com.unicesumar.irrigacao.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Classe AguaSubterranea (GroundWater no diagrama UML do artigo).
 *
 * Elemento opcional do perfil de solo; armazena apenas a profundidade
 * do lencol freatico.
 */
@Entity
@Table(name = "agua_subterranea")
public class AguaSubterranea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Profundidade do lencol freatico (m). */
    private Double profundidade;

    public AguaSubterranea() {
        // Construtor vazio exigido pela JPA.
    }

    public AguaSubterranea(Double profundidade) {
        this.profundidade = profundidade;
    }

    public Long getId() {
        return id;
    }

    public Double getProfundidade() {
        return profundidade;
    }

    public void setProfundidade(Double profundidade) {
        this.profundidade = profundidade;
    }

    @Override
    public String toString() {
        return String.format("AguaSubterranea{id=%d, profundidade=%.2f m}",
                id, profundidade != null ? profundidade : 0.0);
    }
}
