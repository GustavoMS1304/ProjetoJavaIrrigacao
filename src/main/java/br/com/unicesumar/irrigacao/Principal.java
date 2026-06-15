package br.com.unicesumar.irrigacao;

import br.com.unicesumar.irrigacao.dao.JPAUtil;
import br.com.unicesumar.irrigacao.visao.DadosExemplo;
import br.com.unicesumar.irrigacao.visao.JanelaPrincipal;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Ponto de entrada da aplicacao (interface grafica Swing).
 *
 * Baseado no artigo "A UML-based structural study of irrigation-scheduling
 * and water-balance models" (Papajorgji et al., 2002).
 *
 * Demonstra:
 *  - POO   : entidades, encapsulamento, relacionamentos e metodos de calculo (pacote modelo);
 *  - JPA   : persistencia das entidades com Hibernate (pacote dao);
 *  - JDBC  : relatorio com SQL puro (pacote jdbc);
 *  - Swing : interface grafica com tabela e operacoes CRUD (pacote visao).
 */
public class Principal {

    public static void main(String[] args) {
        // Usa a aparencia nativa do sistema operacional.
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignorada) {
            // Se falhar, mantem a aparencia padrao do Swing.
        }

        // Carrega dados de exemplo na primeira execucao (banco vazio).
        new DadosExemplo().carregarSeVazio();

        // Cria e exibe a janela na thread de eventos do Swing (boa pratica).
        SwingUtilities.invokeLater(() -> {
            JanelaPrincipal janela = new JanelaPrincipal();
            janela.setVisible(true);
        });

        // Fecha o EntityManagerFactory ao encerrar a aplicacao.
        Runtime.getRuntime().addShutdownHook(new Thread(JPAUtil::fechar));
    }
}
