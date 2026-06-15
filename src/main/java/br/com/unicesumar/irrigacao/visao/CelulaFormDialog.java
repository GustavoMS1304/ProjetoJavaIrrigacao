package br.com.unicesumar.irrigacao.visao;

import br.com.unicesumar.irrigacao.modelo.AguaSubterranea;
import br.com.unicesumar.irrigacao.modelo.CamadaSolo;
import br.com.unicesumar.irrigacao.modelo.Celula;
import br.com.unicesumar.irrigacao.modelo.Clima;
import br.com.unicesumar.irrigacao.modelo.PerfilSolo;
import br.com.unicesumar.irrigacao.modelo.Planta;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Window;

/**
 * Formulario (JDialog) para cadastrar ou editar uma celula com seus dados
 * de clima, planta e uma camada de solo.
 *
 * Ao confirmar, devolve um objeto Celula montado (POO). A persistencia em si
 * fica a cargo da janela principal, que chama o DAO (JPA).
 */
public class CelulaFormDialog extends JDialog {

    private static final Color AZUL = new Color(6, 90, 130);

    // Campos da celula
    private final JTextField txtNome = new JTextField();
    private final JTextField txtIrrigacao = new JTextField();
    private final JTextField txtNumeroCurva = new JTextField();
    private final JTextField txtAlbedo = new JTextField();

    // Campos do clima
    private final JTextField txtEstacao = new JTextField();
    private final JTextField txtChuva = new JTextField();
    private final JTextField txtRadiacao = new JTextField();
    private final JTextField txtTempMin = new JTextField();
    private final JTextField txtTempMax = new JTextField();

    // Campos da planta
    private final JTextField txtCultura = new JTextField();
    private final JTextField txtIaf = new JTextField();
    private final JTextField txtKc = new JTextField();

    // Campos da camada de solo
    private final JTextField txtSaturacao = new JTextField();
    private final JTextField txtCapacidade = new JTextField();
    private final JTextField txtMurcha = new JTextField();
    private final JTextField txtProfundidade = new JTextField();
    private final JTextField txtUmidade = new JTextField();

    private Celula celula;        // celula em edicao (ou null se nova)
    private boolean confirmado = false;

    public CelulaFormDialog(Window dono, Celula celulaExistente) {
        super(dono, "Celula", ModalityType.APPLICATION_MODAL);
        this.celula = celulaExistente;

        setLayout(new BorderLayout(10, 10));
        add(criarCabecalho(celulaExistente == null), BorderLayout.NORTH);
        add(criarFormulario(), BorderLayout.CENTER);
        add(criarBotoes(), BorderLayout.SOUTH);

        if (celulaExistente != null) {
            preencherCampos(celulaExistente);
        } else {
            preencherPadroes();
        }

        pack();
        setMinimumSize(new Dimension(440, getHeight()));
        setLocationRelativeTo(dono);
    }

    private JPanel criarCabecalho(boolean nova) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(AZUL);
        p.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        JLabel titulo = new JLabel(nova ? "Nova celula" : "Editar celula");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        p.add(titulo, BorderLayout.CENTER);
        return p;
    }

    private JPanel criarFormulario() {
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 6));
        form.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        adicionarSecao(form, "Dados da celula");
        adicionarLinha(form, "Nome:", txtNome);
        adicionarLinha(form, "Irrigacao (mm):", txtIrrigacao);
        adicionarLinha(form, "Numero da curva (SCS):", txtNumeroCurva);
        adicionarLinha(form, "Albedo (0-1):", txtAlbedo);

        adicionarSecao(form, "Dados do clima");
        adicionarLinha(form, "Estacao:", txtEstacao);
        adicionarLinha(form, "Chuva (mm):", txtChuva);
        adicionarLinha(form, "Radiacao solar (MJ/m2):", txtRadiacao);
        adicionarLinha(form, "Temp. minima (C):", txtTempMin);
        adicionarLinha(form, "Temp. maxima (C):", txtTempMax);

        adicionarSecao(form, "Dados da planta");
        adicionarLinha(form, "Cultura:", txtCultura);
        adicionarLinha(form, "Indice area foliar (IAF):", txtIaf);
        adicionarLinha(form, "Coeficiente cultura (Kc):", txtKc);

        adicionarSecao(form, "Camada de solo");
        adicionarLinha(form, "Saturacao:", txtSaturacao);
        adicionarLinha(form, "Capacidade de campo:", txtCapacidade);
        adicionarLinha(form, "Ponto de murcha:", txtMurcha);
        adicionarLinha(form, "Profundidade (mm):", txtProfundidade);
        adicionarLinha(form, "Umidade atual:", txtUmidade);

        return form;
    }

    private void adicionarSecao(JPanel form, String titulo) {
        JLabel lbl = new JLabel(titulo);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        lbl.setForeground(AZUL);
        lbl.setBorder(BorderFactory.createEmptyBorder(8, 0, 2, 0));
        form.add(lbl);
        form.add(new JLabel("")); // celula vazia para completar a linha do grid
    }

    private void adicionarLinha(JPanel form, String rotulo, JTextField campo) {
        form.add(new JLabel(rotulo));
        form.add(campo);
    }

    private JPanel criarBotoes() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> {
            confirmado = false;
            dispose();
        });

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBackground(AZUL);
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setFocusPainted(false);
        btnSalvar.addActionListener(e -> aoSalvar());

        p.add(btnCancelar);
        p.add(btnSalvar);
        return p;
    }

    private void preencherPadroes() {
        txtIrrigacao.setText("0");
        txtNumeroCurva.setText("75");
        txtAlbedo.setText("0.23");
        txtChuva.setText("0");
        txtRadiacao.setText("22");
        txtTempMin.setText("18");
        txtTempMax.setText("30");
        txtIaf.setText("3.0");
        txtKc.setText("1.0");
        txtSaturacao.setText("0.45");
        txtCapacidade.setText("0.32");
        txtMurcha.setText("0.12");
        txtProfundidade.setText("300");
        txtUmidade.setText("0.25");
    }

    private void preencherCampos(Celula c) {
        txtNome.setText(texto(c.getNome()));
        txtIrrigacao.setText(numero(c.getIrrigacao()));
        txtNumeroCurva.setText(numero(c.getNumeroCurvaScs()));
        txtAlbedo.setText(numero(c.getAlbedoSuperficie()));

        Clima clima = c.getClima();
        if (clima != null) {
            txtEstacao.setText(texto(clima.getNomeEstacao()));
            txtChuva.setText(numero(clima.getChuva()));
            txtRadiacao.setText(numero(clima.getRadiacaoSolar()));
            txtTempMin.setText(numero(clima.getTemperaturaMinima()));
            txtTempMax.setText(numero(clima.getTemperaturaMaxima()));
        }

        Planta planta = c.getPlanta();
        if (planta != null) {
            txtCultura.setText(texto(planta.getCultura()));
            txtIaf.setText(numero(planta.getIndiceAreaFoliar()));
            txtKc.setText(numero(planta.getCoeficienteCultura()));
        }

        PerfilSolo perfil = c.getPerfilSolo();
        if (perfil != null && !perfil.getCamadas().isEmpty()) {
            CamadaSolo camada = perfil.getCamadas().get(0);
            txtSaturacao.setText(numero(camada.getSaturacao()));
            txtCapacidade.setText(numero(camada.getCapacidadeCampo()));
            txtMurcha.setText(numero(camada.getPontoMurcha()));
            txtProfundidade.setText(numero(camada.getProfundidade()));
            txtUmidade.setText(numero(camada.getUmidadeAtual()));
        }
    }

    private void aoSalvar() {
        try {
            String nome = txtNome.getText().trim();
            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Informe o nome da celula.",
                        "Validacao", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Reaproveita a celula existente (edicao) ou cria uma nova.
            Celula c = (celula != null) ? celula : new Celula();
            c.setNome(nome);
            c.setIrrigacao(converter(txtIrrigacao));
            c.setNumeroCurvaScs(converter(txtNumeroCurva));
            c.setAlbedoSuperficie(converter(txtAlbedo));

            // Clima
            Clima clima = (c.getClima() != null) ? c.getClima() : new Clima();
            clima.setNomeEstacao(txtEstacao.getText().trim());
            clima.setChuva(converter(txtChuva));
            clima.setRadiacaoSolar(converter(txtRadiacao));
            clima.setTemperaturaMinima(converter(txtTempMin));
            clima.setTemperaturaMaxima(converter(txtTempMax));
            c.setClima(clima);

            // Planta
            Planta planta = (c.getPlanta() != null) ? c.getPlanta() : new Planta();
            planta.setCultura(txtCultura.getText().trim());
            planta.setIndiceAreaFoliar(converter(txtIaf));
            planta.setCoeficienteCultura(converter(txtKc));
            c.setPlanta(planta);

            // Perfil + camada de solo
            PerfilSolo perfil = (c.getPerfilSolo() != null) ? c.getPerfilSolo() : new PerfilSolo(0.5);
            CamadaSolo camada;
            if (!perfil.getCamadas().isEmpty()) {
                camada = perfil.getCamadas().get(0);
            } else {
                camada = new CamadaSolo();
                perfil.adicionarCamada(camada);
            }
            camada.setSaturacao(converter(txtSaturacao));
            camada.setCapacidadeCampo(converter(txtCapacidade));
            camada.setPontoMurcha(converter(txtMurcha));
            camada.setProfundidade(converter(txtProfundidade));
            camada.setUmidadeAtual(converter(txtUmidade));
            if (perfil.getAguaSubterranea() == null) {
                perfil.setAguaSubterranea(new AguaSubterranea(2.0));
            }
            c.setPerfilSolo(perfil);

            this.celula = c;
            this.confirmado = true;
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Verifique os campos numericos. Use ponto como separador decimal.",
                    "Valor invalido", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Double converter(JTextField campo) {
        String s = campo.getText().trim().replace(",", ".");
        if (s.isEmpty()) {
            return 0.0;
        }
        return Double.parseDouble(s);
    }

    private String texto(String s) {
        return s != null ? s : "";
    }

    private String numero(Double d) {
        return d != null ? String.valueOf(d) : "";
    }

    public boolean isConfirmado() {
        return confirmado;
    }

    public Celula getCelula() {
        return celula;
    }
}
