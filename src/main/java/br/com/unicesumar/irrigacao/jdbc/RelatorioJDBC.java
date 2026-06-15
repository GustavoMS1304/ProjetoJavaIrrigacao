package br.com.unicesumar.irrigacao.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Relatorios usando JDBC puro (sem JPA).
 *
 * Este componente cumpre o requisito de JDBC do trabalho: abre uma conexao
 * direta com o MESMO banco H2 usado pela JPA (graca ao parametro AUTO_SERVER=TRUE)
 * e executa SQL diretamente, com JOIN entre as tabelas geradas pela JPA.
 */
public class RelatorioJDBC {

    // Mesma URL configurada no persistence.xml, permitindo acesso simultaneo.
    private static final String URL = "jdbc:h2:file:./data/irrigacaodb;AUTO_SERVER=TRUE";
    private static final String USUARIO = "sa";
    private static final String SENHA = "";

    /** Nomes das colunas do relatorio (usados pela tabela Swing). */
    public static final String[] COLUNAS =
            {"ID", "Celula", "Irrigacao (mm)", "Estacao", "Chuva (mm)", "Cultura", "Kc"};

    private static final String SQL =
            "SELECT c.id, c.nome, c.irrigacao, " +
            "       cl.nome_estacao, cl.chuva, " +
            "       p.cultura, p.coeficiente_cultura " +
            "FROM celula c " +
            "LEFT JOIN clima cl ON c.clima_id = cl.id " +
            "LEFT JOIN planta p ON c.planta_id = p.id " +
            "ORDER BY c.id";

    /**
     * Executa o relatorio via JDBC e devolve as linhas como uma matriz,
     * pronta para ser exibida em uma JTable do Swing.
     */
    public Object[][] consultarCelulas() {
        List<Object[]> linhas = new ArrayList<>();
        try (Connection con = DriverManager.getConnection(URL, USUARIO, SENHA);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(SQL)) {

            while (rs.next()) {
                linhas.add(new Object[]{
                        rs.getLong("id"),
                        protegerNulo(rs.getString("nome")),
                        String.format("%.1f", rs.getDouble("irrigacao")),
                        protegerNulo(rs.getString("nome_estacao")),
                        String.format("%.1f", rs.getDouble("chuva")),
                        protegerNulo(rs.getString("cultura")),
                        String.format("%.2f", rs.getDouble("coeficiente_cultura"))
                });
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao executar relatorio JDBC: " + e.getMessage(), e);
        }
        return linhas.toArray(new Object[0][]);
    }

    /**
     * Versao em console do relatorio (mantida para uso fora da interface grafica).
     */
    public void relatorioCelulas() {
        System.out.println("\n===== RELATORIO VIA JDBC (SQL puro) =====");
        try (Connection con = DriverManager.getConnection(URL, USUARIO, SENHA);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(SQL)) {

            while (rs.next()) {
                System.out.printf("%-4d %-18s %-10.1f %-16s %-8.1f %-14s %-6.2f%n",
                        rs.getLong("id"),
                        protegerNulo(rs.getString("nome")),
                        rs.getDouble("irrigacao"),
                        protegerNulo(rs.getString("nome_estacao")),
                        rs.getDouble("chuva"),
                        protegerNulo(rs.getString("cultura")),
                        rs.getDouble("coeficiente_cultura"));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao executar relatorio JDBC: " + e.getMessage());
        }
    }

    private String protegerNulo(String valor) {
        return valor != null ? valor : "-";
    }
}
