package br.com.unicesumar.irrigacao.dao;

import br.com.unicesumar.irrigacao.modelo.Celula;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

/**
 * DAO (Data Access Object) da entidade Celula, usando JPA/Hibernate.
 *
 * Implementa as operacoes basicas de persistencia (CRUD):
 * criar, listar, buscar, atualizar e remover.
 * Cada metodo controla seu proprio EntityManager e transacao.
 */
public class CelulaDAO {

    /** CREATE - persiste uma nova celula (e tudo que esta em cascata). */
    public void salvar(Celula celula) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(celula);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    /** READ - busca uma celula pelo id. */
    public Celula buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Celula.class, id);
        } finally {
            em.close();
        }
    }

    /** READ - lista todas as celulas. */
    public List<Celula> listarTodas() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Celula> consulta =
                    em.createQuery("SELECT c FROM Celula c ORDER BY c.id", Celula.class);
            return consulta.getResultList();
        } finally {
            em.close();
        }
    }

    /** UPDATE - atualiza uma celula existente. */
    public Celula atualizar(Celula celula) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Celula atualizada = em.merge(celula);
            em.getTransaction().commit();
            return atualizada;
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    /** DELETE - remove a celula pelo id. Retorna true se removeu. */
    public boolean remover(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Celula celula = em.find(Celula.class, id);
            if (celula == null) {
                em.getTransaction().rollback();
                return false;
            }
            em.remove(celula);
            em.getTransaction().commit();
            return true;
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    /** Conta quantas celulas existem (usado para decidir se carrega dados de exemplo). */
    public long contar() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT COUNT(c) FROM Celula c", Long.class)
                    .getSingleResult();
        } finally {
            em.close();
        }
    }
}
