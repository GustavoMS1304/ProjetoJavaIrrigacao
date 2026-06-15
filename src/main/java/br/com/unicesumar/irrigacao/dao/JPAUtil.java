package br.com.unicesumar.irrigacao.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Utilitario que centraliza a criacao do EntityManager da JPA.
 *
 * O EntityManagerFactory e caro de criar, por isso e criado uma unica vez
 * (padrao usado em aplicacoes JPA com transaction-type RESOURCE_LOCAL).
 */
public class JPAUtil {

    private static final EntityManagerFactory FABRICA =
            Persistence.createEntityManagerFactory("irrigacaoPU");

    private JPAUtil() {
        // Classe utilitaria: nao deve ser instanciada.
    }

    public static EntityManager getEntityManager() {
        return FABRICA.createEntityManager();
    }

    public static void fechar() {
        if (FABRICA.isOpen()) {
            FABRICA.close();
        }
    }
}
