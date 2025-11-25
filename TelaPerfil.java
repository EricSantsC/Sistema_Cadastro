package com.avaliacao.view;

import com.avaliacao.dao.PerfilDAO;
import com.avaliacao.model.Perfil;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TelaPerfil extends JFrame {

    private String perfilUsuario;

    private JTextField txtId, txtNome, txtDescricao;
    private JButton btnIncluir, btnEditar, btnExcluir, btnLimpar;
    private JTable tabelaPerfis;
    private DefaultTableModel tableModel;
    private PerfilDAO perfilDAO;

    public TelaPerfil(String perfilUsuario) {
        this.perfilUsuario = perfilUsuario;
        perfilDAO = new PerfilDAO();
        initComponents();
        carregarTabela();
    }

    private void initComponents() {
        setTitle("Cadastro de Perfis");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        txtId = new JTextField(5);
        txtId.setEditable(false);
        txtNome = new JTextField(20);
        txtDescricao = new JTextField(20);

        formPanel.add(new JLabel("ID:"));
        formPanel.add(txtId);
        formPanel.add(new JLabel("Nome:"));
        formPanel.add(txtNome);
        formPanel.add(new JLabel("Descrição:"));
        formPanel.add(txtDescricao);

        // Painel de Botões
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnIncluir = new JButton("Incluir");
        btnEditar = new JButton("Editar");
        btnExcluir = new JButton("Excluir");
        btnLimpar = new JButton("Limpar");
        
        buttonPanel.add(btnIncluir);
        buttonPanel.add(btnEditar);
        buttonPanel.add(btnExcluir);
        buttonPanel.add(btnLimpar);

        tableModel = new DefaultTableModel(new Object[]{"ID", "Nome", "Descrição"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaPerfis = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tabelaPerfis);

        add(formPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
    
        if (!perfilUsuario.equalsIgnoreCase("Administrador")) {
            btnIncluir.setEnabled(false);
            btnEditar.setEnabled(false);
            btnExcluir.setEnabled(false);
        }
        btnIncluir.addActionListener(e -> incluirPerfil());
        btnEditar.addActionListener(e -> editarPerfil());
        btnExcluir.addActionListener(e -> excluirPerfil());
        btnLimpar.addActionListener(e -> limparCampos());
        tabelaPerfis.getSelectionModel().addListSelectionListener(e -> preencherFormulario());
    }

    private void carregarTabela() {
        tableModel.setRowCount(0); 
        try {
            List<Perfil> perfis = perfilDAO.listar();
            for (Perfil p : perfis) {
                tableModel.addRow(new Object[]{p.getId(), p.getNome(), p.getDescricao()});
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar perfis: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void incluirPerfil() {
        if (txtNome.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "O campo Nome é obrigatório.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Perfil perfil = new Perfil();
        perfil.setNome(txtNome.getText());
        perfil.setDescricao(txtDescricao.getText());

        try {
            perfilDAO.incluir(perfil);
            JOptionPane.showMessageDialog(this, "Perfil incluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            limparCampos();
            carregarTabela();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao incluir perfil: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editarPerfil() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um perfil para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Perfil perfil = new Perfil();
        perfil.setId(Integer.parseInt(txtId.getText()));
        perfil.setNome(txtNome.getText());
        perfil.setDescricao(txtDescricao.getText());

        try {
            perfilDAO.editar(perfil);
            JOptionPane.showMessageDialog(this, "Perfil editado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            limparCampos();
            carregarTabela();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao editar perfil: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void excluirPerfil() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um perfil para excluir.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir este perfil?", "Confirmação", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                perfilDAO.excluir(Integer.parseInt(txtId.getText()));
                JOptionPane.showMessageDialog(this, "Perfil excluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                limparCampos();
                carregarTabela();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao excluir perfil. Verifique se há usuários associados: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void preencherFormulario() {
        int linha = tabelaPerfis.getSelectedRow();
        if (linha != -1) {
            txtId.setText(tableModel.getValueAt(linha, 0).toString());
            txtNome.setText(tableModel.getValueAt(linha, 1).toString());
            txtDescricao.setText(tableModel.getValueAt(linha, 2).toString());
        }
    }

    private void limparCampos() {
        txtId.setText("");
        txtNome.setText("");
        txtDescricao.setText("");
        tabelaPerfis.clearSelection();
    }
}