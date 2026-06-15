package br.com.unicesumar.irrigacao.visao;

import br.com.unicesumar.irrigacao.dao.CelulaDAO;
import br.com.unicesumar.irrigacao.jdbc.RelatorioJDBC;
import br.com.unicesumar.irrigacao.modelo.CamadaSolo;
import br.com.unicesumar.irrigacao.modelo.Celula;
import br.com.unicesumar.irrigacao.servico.BalancoHidricoServico;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import javax.swing.ScrollPaneConstants;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;

/**
 * Janela principal da aplicacao (Swing).
 *
 * Exibe as celulas em uma tabela (JTable) e oferece botoes para as operacoes
 * basicas (CRUD), o calculo de balanco hidrico e o relatorio via JDBC.
 *
 * Toda a logica de dominio (POO), persistencia (JPA) e relatorio (JDBC)
 * permanece nos pacotes modelo, dao, servico e jdbc — esta classe apenas
 * cuida da interface grafica.
 */
public class JanelaPrincipal extends JFrame {

    private static final Color AZUL = new Color(6, 90, 130);
    private static final Color AZUL_ESCURO = new Color(33, 41, 92);

    private final CelulaDAO celulaDAO = new CelulaDAO();
    private final BalancoHidricoServico balancoServico = new BalancoHidricoServico();
    private final RelatorioJDBC relatorioJDBC = new RelatorioJDBC();

    private final DefaultTableModel modeloTabela =
            new DefaultTableModel(new String[]{"ID", "Celula", "Irrigacao (mm)", "Cultura", "Estacao"}, 0) {
                @Override
                public boolean isCellEditable(int linha, int coluna) {
                    return false; // tabela somente leitura
                }
            };
    private final JTable tabela = new JTable(modeloTabela);

    public JanelaPrincipal() {
        super("Sistema de Balanco Hidrico e Irrigacao - UniCesumar");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(0, 0));

        add(criarCabecalho(), BorderLayout.NORTH);
        add(criarTabela(), BorderLayout.CENTER);
        add(criarBotoes(), BorderLayout.SOUTH);

        atualizarTabela();

        setMinimumSize(new Dimension(720, 460));
        pack();
        setLocationRelativeTo(null);
    }

    private JPanel criarCabecalho() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(AZUL_ESCURO);
        p.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JLabel titulo = new JLabel("Sistema de Balanco Hidrico e Irrigacao");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 20));

        JLabel sub = new JLabel("Programacao Avancada  •  POO + JPA + JDBC");
        sub.setForeground(new Color(190, 227, 236));
        sub.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JPanel textos = new JPanel(new BorderLayout());
        textos.setOpaque(false);
        textos.add(titulo, BorderLayout.NORTH);
        textos.add(sub, BorderLayout.SOUTH);

        p.add(textos, BorderLayout.WEST);
        return p;
    }

    private JScrollPane criarTabela() {
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setRowHeight(26);
        tabela.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        tabela.getTableHeader().setBackground(AZUL);
        tabela.getTableHeader().setForeground(Color.WHITE);
        tabela.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBorder(BorderFactory.createEmptyBorder(12, 16, 8, 16));
        return scroll;
    }

    private JPanel criarBotoes() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 10));
        p.setBorder(BorderFactory.createEmptyBorder(0, 8, 6, 8));

        p.add(botao("Novo", AZUL, e -> aoNovo()));
        p.add(botao("Editar", AZUL, e -> aoEditar()));
        p.add(botao("Remover", new Color(178, 34, 34), e -> aoRemover()));
        p.add(botao("Balanco hidrico", AZUL_ESCURO, e -> aoCalcularBalanco()));
        p.add(botao("Relatorio JDBC", AZUL_ESCURO, e -> aoRelatorioJDBC()));
        p.add(botao("Atualizar", new Color(100, 116, 139), e -> atualizarTabela()));
        return p;
    }

    private JButton botao(String texto, Color cor, java.awt.event.ActionListener acao) {
        JButton b = new JButton(texto);
        b.setBackground(cor);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.addActionListener(acao);
        return b;
    }

    // ------------------- Acoes (CRUD) -------------------

    /** READ - recarrega a tabela a partir do banco (JPA). */
    private void atualizarTabela() {
        modeloTabela.setRowCount(0);
        List<Celula> celulas = celulaDAO.listarTodas();
        for (Celula c : celulas) {
            String cultura = (c.getPlanta() != null) ? c.getPlanta().getCultura() : "-";
            String estacao = (c.getClima() != null) ? c.getClima().getNomeEstacao() : "-";
            modeloTabela.addRow(new Object[]{
                    c.getId(),
                    c.getNome(),
                    c.getIrrigacao() != null ? String.format("%.1f", c.getIrrigacao()) : "0.0",
                    cultura,
                    estacao
            });
        }
    }

    /** CREATE - abre o formulario e persiste a nova celula. */
    private void aoNovo() {
        CelulaFormDialog dialogo = new CelulaFormDialog(this, null);
        dialogo.setVisible(true);
        if (dialogo.isConfirmado()) {
            celulaDAO.salvar(dialogo.getCelula());
            atualizarTabela();
            JOptionPane.showMessageDialog(this, "Celula cadastrada com sucesso!");
        }
    }

    /** UPDATE - abre o formulario preenchido e atualiza a celula. */
    private void aoEditar() {
        Long id = idSelecionado();
        if (id == null) {
            return;
        }
        Celula celula = celulaDAO.buscarPorId(id);
        if (celula == null) {
            JOptionPane.showMessageDialog(this, "Celula nao encontrada.");
            return;
        }
        CelulaFormDialog dialogo = new CelulaFormDialog(this, celula);
        dialogo.setVisible(true);
        if (dialogo.isConfirmado()) {
            celulaDAO.atualizar(dialogo.getCelula());
            atualizarTabela();
            JOptionPane.showMessageDialog(this, "Celula atualizada com sucesso!");
        }
    }

    /** DELETE - remove a celula selecionada apos confirmacao. */
    private void aoRemover() {
        Long id = idSelecionado();
        if (id == null) {
            return;
        }
        int opcao = JOptionPane.showConfirmDialog(this,
                "Remover a celula selecionada?", "Confirmar remocao",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (opcao == JOptionPane.YES_OPTION) {
            boolean removida = celulaDAO.remover(id);
            atualizarTabela();
            JOptionPane.showMessageDialog(this,
                    removida ? "Celula removida." : "Celula nao encontrada.");
        }
    }

    /** Calcula e exibe o balanco hidrico da celula selecionada. */
    private void aoCalcularBalanco() {
        Long id = idSelecionado();
        if (id == null) {
            return;
        }
        Celula celula = celulaDAO.buscarPorId(id);
        if (celula == null) {
            JOptionPane.showMessageDialog(this, "Celula nao encontrada.");
            return;
        }
        String resultado = balancoServico.calcular(celula);
        mostrarTexto("Balanco hidrico - " + celula.getNome(), resultado);
    }

    /** Executa o relatorio via JDBC e exibe em uma nova janela com tabela. */
    private void aoRelatorioJDBC() {
        try {
            Object[][] dados = relatorioJDBC.consultarCelulas();
            DefaultTableModel modelo = new DefaultTableModel(dados, RelatorioJDBC.COLUNAS) {
                @Override
                public boolean isCellEditable(int linha, int coluna) {
                    return false;
                }
            };
            JTable tabelaRel = new JTable(modelo);
            tabelaRel.setRowHeight(24);

            JFrame janela = new JFrame("Relatorio via JDBC (SQL puro)");
            janela.setLayout(new BorderLayout());
            JLabel info = new JLabel("  Consulta SQL com JOIN entre celula, clima e planta (acesso direto via JDBC)");
            info.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
            janela.add(info, BorderLayout.NORTH);
            janela.add(new JScrollPane(tabelaRel), BorderLayout.CENTER);
            janela.setSize(700, 320);
            janela.setLocationRelativeTo(this);
            janela.setVisible(true);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Erro JDBC", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ------------------- Auxiliares -------------------

    private Long idSelecionado() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione uma celula na tabela.");
            return null;
        }
        return (Long) modeloTabela.getValueAt(linha, 0);
    }

    private void mostrarTexto(String titulo, String conteudo) {
        JTextArea area = new JTextArea(conteudo, 14, 44);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(area,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        JOptionPane.showMessageDialog(this, scroll, titulo, JOptionPane.INFORMATION_MESSAGE);
    }
}
