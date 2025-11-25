package com.avaliacao.view;

import com.avaliacao.dao.PerfilDAO;
import com.avaliacao.dao.UsuarioDAO;
import com.avaliacao.model.Perfil;
import com.avaliacao.model.Usuario;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TelaUsuario extends JFrame {

    private String perfilUsuario;

    private JTextField txtId, txtNome, txtLogin;
    private JPasswordField txtSenha;
    private JComboBox<Perfil> cmbPerfil;
    private JButton btnIncluir, btnEditar, btnExcluir, btnLimpar;
    private JTable tabelaUsuarios;
    private DefaultTableModel tableModel;
    private UsuarioDAO usuarioDAO;
    private PerfilDAO perfilDAO;

    public TelaUsuario(String perfilUsuario) {
        this.perfilUsuario = perfilUsuario;
        usuarioDAO = new UsuarioDAO();
        perfilDAO = new PerfilDAO();
        initComponents();
        carregarPerfis();
        carregarTabela();
    }

    private void initComponents() {
        setTitle("Cadastro de Usuários");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        
        // Painel de Formulário
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        txtId = new JTextField(5);
        txtId.setEditable(false);
        txtNome = new JTextField(20);
        txtLogin = new JTextField(20);
        txtSenha = new JPasswordField(20);
        cmbPerfil = new JComboBox<>();

        formPanel.add(new JLabel("ID:"));
        formPanel.add(txtId);
        formPanel.add(new JLabel("Nome:"));
        formPanel.add(txtNome);
        formPanel.add(new JLabel("Login:"));
        formPanel.add(txtLogin);
        formPanel.add(new JLabel("Senha:"));
        formPanel.add(txtSenha);
        formPanel.add(new JLabel("Perfil:"));
        formPanel.add(cmbPerfil);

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

        tableModel = new DefaultTableModel(new Object[]{"ID", "Nome", "Login", "Perfil"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaUsuarios = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tabelaUsuarios);

        add(formPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        if (!perfilUsuario.equalsIgnoreCase("Administrador")) {
            btnIncluir.setEnabled(false);
            btnEditar.setEnabled(false);
            btnExcluir.setEnabled(false);
        }
        btnIncluir.addActionListener(e -> incluirUsuario());
        btnEditar.addActionListener(e -> editarUsuario());
        btnExcluir.addActionListener(e -> excluirUsuario());
        btnLimpar.addActionListener(e -> limparCampos());
        tabelaUsuarios.getSelectionModel().addListSelectionListener(e -> preencherFormulario());
    }
    
    private void carregarPerfis() {
        try {
            List<Perfil> perfis = perfilDAO.listar();
            cmbPerfil.removeAllItems();
            for (Perfil p : perfis) {
                cmbPerfil.addItem(p);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar perfis: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void carregarTabela() {
        tableModel.setRowCount(0); // Limpa a tabela
        try {
            List<Usuario> usuarios = usuarioDAO.listar();
            for (Usuario u : usuarios) {
                tableModel.addRow(new Object[]{u.getId(), u.getNome(), u.getLogin(), u.getPerfil().getNome()});
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar usuários: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void incluirUsuario() {
        if (txtNome.getText().isEmpty() || txtLogin.getText().isEmpty() || txtSenha.getPassword().length == 0 || cmbPerfil.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Usuario usuario = new Usuario();
        usuario.setNome(txtNome.getText());
        usuario.setLogin(txtLogin.getText());
        usuario.setSenha(new String(txtSenha.getPassword()));
        usuario.setPerfil((Perfil) cmbPerfil.getSelectedItem());

        try {
            usuarioDAO.incluir(usuario);
            JOptionPane.showMessageDialog(this, "Usuário incluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            limparCampos();
            carregarTabela();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao incluir usuário: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editarUsuario() {
        if (txtId.getText().isEmpty() || txtNome.getText().isEmpty() || txtLogin.getText().isEmpty() || cmbPerfil.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Selecione um usuário e preencha os campos.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Usuario usuario = new Usuario();
        usuario.setId(Integer.parseInt(txtId.getText()));
        usuario.setNome(txtNome.getText());
        usuario.setLogin(txtLogin.getText());
        
        // Se a senha foi alterada, usa a nova. Caso contrário, mantém a antiga (não ideal, mas prático para este exercício)
        if (txtSenha.getPassword().length > 0) {
            usuario.setSenha(new String(txtSenha.getPassword()));
        } else {
            // Em um sistema real, você buscaria a senha antiga do banco de dados
            // Para simplificar, vamos assumir que se o campo estiver vazio, a senha não mudou.
            // O DAO deve ser capaz de lidar com a atualização parcial.
            // Para este exemplo, vamos simplificar e exigir que a senha seja preenchida na edição.
            JOptionPane.showMessageDialog(this, "Por favor, preencha a senha para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        usuario.setPerfil((Perfil) cmbPerfil.getSelectedItem());

        try {
            usuarioDAO.editar(usuario);
            JOptionPane.showMessageDialog(this, "Usuário editado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            limparCampos();
            carregarTabela();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao editar usuário: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void excluirUsuario() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um usuário para excluir.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir este usuário?", "Confirmação", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                usuarioDAO.excluir(Integer.parseInt(txtId.getText()));
                JOptionPane.showMessageDialog(this, "Usuário excluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                limparCampos();
                carregarTabela();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao excluir usuário: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void preencherFormulario() {
        int linha = tabelaUsuarios.getSelectedRow();
        if (linha != -1) {
            try {
                int id = (int) tableModel.getValueAt(linha, 0);
                List<Usuario> usuarios = usuarioDAO.listar();
                Usuario usuarioSelecionado = usuarios.stream().filter(u -> u.getId() == id).findFirst().orElse(null);
                
                if (usuarioSelecionado != null) {
                    txtId.setText(String.valueOf(usuarioSelecionado.getId()));
                    txtNome.setText(usuarioSelecionado.getNome());
                    txtLogin.setText(usuarioSelecionado.getLogin());
                    txtSenha.setText(usuarioSelecionado.getSenha()); // Não ideal, mas para fins de teste
                    
                    // Seleciona o perfil correto no ComboBox
                    for (int i = 0; i < cmbPerfil.getItemCount(); i++) {
                        if (cmbPerfil.getItemAt(i).getId() == usuarioSelecionado.getPerfil().getId()) {
                            cmbPerfil.setSelectedIndex(i);
                            break;
                        }
                    }
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao buscar detalhes do usuário: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void limparCampos() {
        txtId.setText("");
        txtNome.setText("");
        txtLogin.setText("");
        txtSenha.setText("");
        cmbPerfil.setSelectedIndex(-1);
        tabelaUsuarios.clearSelection();
    }
}