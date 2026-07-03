package view;

import controller.ProjetoController;
import controller.TarefaController;
import model.Projeto;
import model.Tarefa;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class TelaTarefa extends JFrame {

    public JTextField txtId;
    public JTextField txtTitulo;
    public JTextField txtResponsavel;
    public JComboBox<String> cbPrioridade;
    public JComboBox<Projeto> cbProjeto;
    public JButton btnSalvar;
    public JButton btnExcluir;

    public JTable tabela;
    private DefaultTableModel modeloTabela;
    private TarefaController tarefaController;
    private ProjetoController projetoController;

    public TelaTarefa() {
        tarefaController = new TarefaController();
        projetoController = new ProjetoController();

        setTitle("Gerenciamento de Projetos - Tarefa");
        setSize(600, 650);
        setMinimumSize(new Dimension(550, 600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel painelCabecalho = new JPanel(new BorderLayout(10, 5));
        JLabel lblIcone = new JLabel(UIManager.getIcon("FileView.computerIcon")); // Ícone nativo
        lblIcone.setPreferredSize(new Dimension(48, 48));

        JPanel painelTextosCabecalho = new JPanel(new GridLayout(2, 1));
        JLabel lblTitulo = new JLabel("Cadastro de Tarefa");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        JLabel lblSubtitulo = new JLabel("Cadastre ou exclua tarefas.");
        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 12));

        painelTextosCabecalho.add(lblTitulo);
        painelTextosCabecalho.add(lblSubtitulo);

        painelCabecalho.add(lblIcone, BorderLayout.WEST);
        painelCabecalho.add(painelTextosCabecalho, BorderLayout.CENTER);

        JPanel painelDados = new JPanel(new BorderLayout(5, 10));
        painelDados.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Dados da Tarefa",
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
        txtId.setBackground(new Color(230, 230, 230));
        painelCampos.add(txtId, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.2;
        painelCampos.add(new JLabel("Título:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 0.8;
        txtTitulo = new JTextField();
        painelCampos.add(txtTitulo, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.2;
        painelCampos.add(new JLabel("Responsável:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 0.8;
        txtResponsavel = new JTextField();
        painelCampos.add(txtResponsavel, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.2;
        painelCampos.add(new JLabel("Prioridade:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3; gbc.weightx = 0.8;
        cbPrioridade = new JComboBox<>(new String[]{"Baixa", "Média", "Alta"});
        painelCampos.add(cbPrioridade, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.2;
        painelCampos.add(new JLabel("Projeto:"), gbc);
        gbc.gridx = 1; gbc.gridy = 4; gbc.weightx = 0.8;
        cbProjeto = new JComboBox<>();
        painelCampos.add(cbProjeto, gbc);


        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        btnSalvar = new JButton("Salvar", UIManager.getIcon("FileView.floppyDriveIcon"));
        btnExcluir = new JButton("Excluir", UIManager.getIcon("Table.ascendingSortIcon"));
        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnExcluir);

        painelDados.add(painelCampos, BorderLayout.CENTER);
        painelDados.add(painelBotoes, BorderLayout.SOUTH);

        JPanel painelTabela = new JPanel(new BorderLayout(5, 5));
        painelTabela.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Tarefas Cadastradas",
                TitledBorder.LEFT, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 12)));

        modeloTabela = new DefaultTableModel(new Object[]{"ID", "Título", "Responsável", "Prioridade", "Projeto"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        tabela = new JTable(modeloTabela);
        tabela.setRowHeight(22);
        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setPreferredSize(new Dimension(450, 150));
        painelTabela.add(scroll, BorderLayout.CENTER);

        JPanel painelRodape = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel lblInfo = new JLabel("Selecione uma tarefa na tabela para editar ou excluir.");
        lblInfo.setIcon(UIManager.getIcon("OptionPane.informationIcon"));
        lblInfo.setFont(new Font("SansSerif", Font.PLAIN, 11));
        painelRodape.add(lblInfo);

        // Evento da Tabela
        tabela.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int linha = tabela.getSelectedRow();
                if (linha != -1) {
                    txtId.setText(tabela.getValueAt(linha, 0).toString());
                    txtTitulo.setText(tabela.getValueAt(linha, 1).toString());
                    txtResponsavel.setText(tabela.getValueAt(linha, 2).toString());
                    cbPrioridade.setSelectedItem(tabela.getValueAt(linha, 3).toString());
                    selecionarProjetoNoCombo(tabela.getValueAt(linha, 4).toString());
                }
            }
        });

        btnSalvar.addActionListener(e -> salvarTarefa());
        btnExcluir.addActionListener(e -> excluirTarefa());

        JPanel painelSuperior = new JPanel(new BorderLayout(0, 10));
        painelSuperior.add(painelCabecalho, BorderLayout.NORTH);
        painelSuperior.add(painelDados, BorderLayout.CENTER);

        painelPrincipal.add(painelSuperior, BorderLayout.NORTH);
        painelPrincipal.add(painelTabela, BorderLayout.CENTER);
        painelPrincipal.add(painelRodape, BorderLayout.SOUTH);

        add(painelPrincipal);

        carregarProjetosNoCombo();
        atualizarTabela();
        setVisible(true);
    }

    private void salvarTarefa() {
        try {
            if (cbProjeto.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Cadastre um projeto antes de salvar uma tarefa!");
                return;
            }
            Tarefa tarefa = new Tarefa();
            tarefa.setTitulo(txtTitulo.getText());
            tarefa.setResponsavel(txtResponsavel.getText());
            tarefa.setPrioridade(cbPrioridade.getSelectedItem().toString());
            tarefa.setProjeto((Projeto) cbProjeto.getSelectedItem());

            tarefaController.salvar(tarefa);
            JOptionPane.showMessageDialog(this, "Tarefa salva com sucesso!");
            limparCampos();
            atualizarTabela();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar tarefa!\n" + ex.getMessage());
        }
    }

    private void excluirTarefa() {
        try {
            if (txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Selecione uma tarefa na tabela para excluir.");
                return;
            }
            int id = Integer.parseInt(txtId.getText());
            tarefaController.excluir(id);
            JOptionPane.showMessageDialog(this, "Tarefa excluída!");
            limparCampos();
            atualizarTabela();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void atualizarTabela() {
        try {
            modeloTabela.setNumRows(0);
            List<Tarefa> lista = tarefaController.listar();
            for (Tarefa t : lista) {
                modeloTabela.addRow(new Object[]{
                        t.getId(),
                        t.getTitulo(),
                        t.getResponsavel(),
                        t.getPrioridade(),
                        t.getProjeto() != null ? t.getProjeto().getNome() : "Sem Projeto"
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar tarefas: " + e.getMessage());
        }
    }

    private void carregarProjetosNoCombo() {
        try {
            cbProjeto.removeAllItems();
            List<Projeto> projetos = projetoController.listar();
            for (Projeto p : projetos) { cbProjeto.addItem(p); }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar projetos: " + e.getMessage());
        }
    }

    private void selecionarProjetoNoCombo(String nomeProjeto) {
        for (int i = 0; i < cbProjeto.getItemCount(); i++) {
            if (cbProjeto.getItemAt(i).getNome().equals(nomeProjeto)) {
                cbProjeto.setSelectedIndex(i);
                break;
            }
        }
    }

    private void limparCampos() {
        txtId.setText("");
        txtTitulo.setText("");
        txtResponsavel.setText("");
        cbPrioridade.setSelectedIndex(0);
        if (cbProjeto.getItemCount() > 0) cbProjeto.setSelectedIndex(0);
        tabela.clearSelection();
        txtTitulo.requestFocus();
    }
}