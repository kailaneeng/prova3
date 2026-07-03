package view;

import controller.ProjetoController;
import model.Projeto;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.List;

public class TelaProjeto extends JFrame {

    public JTextField txtId;
    public JTextField txtNome;
    public JTextField txtCliente;
    public JTextField txtPrazo;

    public JButton btnSalvar;
    public JButton btnExcluir;

    public JTable tabela;
    private DefaultTableModel modeloTabela;
    private ProjetoController controller;

    public TelaProjeto() {
        controller = new ProjetoController();

        setTitle("Gerenciamento de Projetos - Projeto");
        setSize(550, 600);
        setMinimumSize(new Dimension(500, 550));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel painelCabecalho = new JPanel(new BorderLayout(10, 5));
        JLabel lblIcone = new JLabel(UIManager.getIcon("FileView.directoryIcon")); // Ícone de pasta nativo
        lblIcone.setPreferredSize(new Dimension(48, 48));

        JPanel painelTextosCabecalho = new JPanel(new GridLayout(2, 1));
        JLabel lblTitulo = new JLabel("Cadastro de Projeto");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        JLabel lblSubtitulo = new JLabel("Cadastre ou exclua projetos.");
        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 12));

        painelTextosCabecalho.add(lblTitulo);
        painelTextosCabecalho.add(lblSubtitulo);

        painelCabecalho.add(lblIcone, BorderLayout.WEST);
        painelCabecalho.add(painelTextosCabecalho, BorderLayout.CENTER);

        JPanel painelDados = new JPanel(new BorderLayout(5, 10));
        painelDados.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Dados do Projeto",
                TitledBorder.LEFT, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 12)));

        JPanel painelCampos = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.2;
        painelCampos.add(new JLabel("ID:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.8;
        txtId = new JTextField();
        txtId.setEditable(false);
        txtId.setBackground(new Color(230, 230, 230)); // Cor cinza claro igual à foto
        painelCampos.add(txtId, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.2;
        painelCampos.add(new JLabel("Nome:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 0.8;
        txtNome = new JTextField();
        painelCampos.add(txtNome, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.2;
        painelCampos.add(new JLabel("Cliente:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 0.8;
        txtCliente = new JTextField();
        painelCampos.add(txtCliente, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.2;
        painelCampos.add(new JLabel("Prazo:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3; gbc.weightx = 0.8;
        txtPrazo = new JTextField();
        painelCampos.add(txtPrazo, gbc);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        btnSalvar = new JButton("Salvar", UIManager.getIcon("FileView.floppyDriveIcon"));
        btnExcluir = new JButton("Excluir", UIManager.getIcon("Table.ascendingSortIcon"));

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnExcluir);

        painelDados.add(painelCampos, BorderLayout.CENTER);
        painelDados.add(painelBotoes, BorderLayout.SOUTH);

        JPanel painelTabela = new JPanel(new BorderLayout(5, 5));
        painelTabela.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Projetos Cadastrados",
                TitledBorder.LEFT, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 12)));

        modeloTabela = new DefaultTableModel(new Object[]{"ID", "Nome", "Cliente", "Prazo"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        tabela = new JTable(modeloTabela);
        tabela.setRowHeight(22);
        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setPreferredSize(new Dimension(400, 150));
        painelTabela.add(scroll, BorderLayout.CENTER);

        JPanel painelRodape = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel lblInfo = new JLabel("Selecione um projeto na tabela para editar ou excluir.");
        lblInfo.setIcon(UIManager.getIcon("OptionPane.informationIcon"));
        lblInfo.setFont(new Font("SansSerif", Font.PLAIN, 11));
        painelRodape.add(lblInfo);

        tabela.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int linha = tabela.getSelectedRow();
                if (linha != -1) {
                    txtId.setText(tabela.getValueAt(linha, 0).toString());
                    txtNome.setText(tabela.getValueAt(linha, 1).toString());
                    txtCliente.setText(tabela.getValueAt(linha, 2).toString());
                    txtPrazo.setText(tabela.getValueAt(linha, 3).toString());
                }
            }
        });

        btnSalvar.addActionListener(e -> salvarProjeto());
        btnExcluir.addActionListener(e -> excluirProjeto());

        JPanel painelSuperior = new JPanel(new BorderLayout(0, 10));
        painelSuperior.add(painelCabecalho, BorderLayout.NORTH);
        painelSuperior.add(painelDados, BorderLayout.CENTER);

        painelPrincipal.add(painelSuperior, BorderLayout.NORTH);
        painelPrincipal.add(painelTabela, BorderLayout.CENTER);
        painelPrincipal.add(painelRodape, BorderLayout.SOUTH);

        add(painelPrincipal);

        atualizarTabela();
        setVisible(true);
    }

    private void salvarProjeto() {
        try {
            Projeto projeto = new Projeto();
            projeto.setNome(txtNome.getText());
            projeto.setCliente(txtCliente.getText());
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            projeto.setPrazo(sdf.parse(txtPrazo.getText()));

            controller.salvar(projeto);
            JOptionPane.showMessageDialog(this, "Projeto salvo com sucesso!");
            limparCampos();
            atualizarTabela();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar!\nVerifique se o prazo está no formato dia/mês/ano (ex: 30/06/2025).\n" + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void excluirProjeto() {
        try {
            if (txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Selecione um projeto na tabela para excluir.");
                return;
            }
            int id = Integer.parseInt(txtId.getText());
            controller.excluir(id);
            JOptionPane.showMessageDialog(this, "Projeto excluído!");
            limparCampos();
            atualizarTabela();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void atualizarTabela() {
        try {
            modeloTabela.setNumRows(0);
            List<Projeto> lista = controller.listar();
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            for (Projeto p : lista) {
                modeloTabela.addRow(new Object[]{
                        p.getId(),
                        p.getNome(),
                        p.getCliente(),
                        p.getPrazo() != null ? sdf.format(p.getPrazo()) : ""
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar tabela: " + e.getMessage());
        }
    }

    private void limparCampos() {
        txtId.setText("");
        txtNome.setText("");
        txtCliente.setText("");
        txtPrazo.setText("");
        tabela.clearSelection();
        txtNome.requestFocus();
    }
}