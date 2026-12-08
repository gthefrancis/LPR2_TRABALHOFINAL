package view;

import dao.AlunoDAO;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import model.Aluno;
import util.JsonConverter;

/**
 * Tela principal para cadastro de aluno de academia.
 */
public class TelaCadastroAluno extends JFrame {

    private final JTextField txtNome = new JTextField(24);
    private final JTextField txtIdade = new JTextField(24);
    private final JTextField txtPeso = new JTextField(24);
    private final JTextField txtAltura = new JTextField(24);
    private final JTextField txtObjetivo = new JTextField(24);

    private final JButton btnIncluir = new JButton("Incluir");
    private final JButton btnLimpar = new JButton("Limpar");
    private final JButton btnApresentaDados = new JButton("Apresenta Dados");
    private final JButton btnSair = new JButton("Sair");

    private final AlunoDAO alunoDAO = new AlunoDAO();

    public TelaCadastroAluno() {
        super("Cadastro de Aluno - Academia");
        inicializarInterface();
        registrarEventos();
    }

    private void inicializarInterface() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel painelCampos = new JPanel(new GridBagLayout());
        painelCampos.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        adicionarLinha(painelCampos, gbc, 0, "Nome:", txtNome);
        adicionarLinha(painelCampos, gbc, 1, "Idade:", txtIdade);
        adicionarLinha(painelCampos, gbc, 2, "Peso:", txtPeso);
        adicionarLinha(painelCampos, gbc, 3, "Altura:", txtAltura);
        adicionarLinha(painelCampos, gbc, 4, "Objetivo:", txtObjetivo);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        painelBotoes.add(btnIncluir);
        painelBotoes.add(btnLimpar);
        painelBotoes.add(btnApresentaDados);
        painelBotoes.add(btnSair);

        add(painelCampos, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private void adicionarLinha(JPanel painel, GridBagConstraints gbc, int linha, String rotulo, JTextField campo) {
        gbc.gridx = 0;
        gbc.gridy = linha;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        painel.add(new JLabel(rotulo), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        painel.add(campo, gbc);
    }

    private void registrarEventos() {
        btnIncluir.addActionListener(e -> incluirAluno());
        btnLimpar.addActionListener(e -> limparCampos());
        btnApresentaDados.addActionListener(e -> apresentarDadosJson());
        btnSair.addActionListener(e -> sair());
    }

    private Aluno lerAlunoDaTela() {
        String nome = txtNome.getText().trim();
        int idade = Integer.parseInt(txtIdade.getText().trim());
        float peso = Float.parseFloat(txtPeso.getText().trim().replace(",", "."));
        float altura = Float.parseFloat(txtAltura.getText().trim().replace(",", "."));
        String objetivo = txtObjetivo.getText().trim();

        return new Aluno(nome, idade, peso, altura, objetivo);
    }

    private void incluirAluno() {
        try {
            Aluno aluno = lerAlunoDaTela();
            alunoDAO.incluir(aluno);
            JOptionPane.showMessageDialog(
                    this,
                    "Aluno incluído no banco de dados com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Verifique os valores numéricos de Idade, Peso e Altura.",
                    "Erro de Conversão",
                    JOptionPane.ERROR_MESSAGE
            );
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao incluir no banco de dados:\n" + ex.getMessage(),
                    "Erro de Banco de Dados",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limparCampos() {
        txtNome.setText("");
        txtIdade.setText("");
        txtPeso.setText("");
        txtAltura.setText("");
        txtObjetivo.setText("");
        txtNome.requestFocus();
    }

    private void apresentarDadosJson() {
        try {
            Aluno aluno = lerAlunoDaTela();
            String json = JsonConverter.toJson(aluno);
            JOptionPane.showMessageDialog(
                    this,
                    json,
                    "Dados do Aluno (JSON)",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Preencha Idade, Peso e Altura com números válidos para converter para JSON.",
                    "Erro de Conversão",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void sair() {
        dispose();
        System.exit(0);
    }
}
