package com.avaliacao.view;

import com.avaliacao.dao.UsuarioDAO;
import com.avaliacao.model.Usuario;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import javax.swing.*;

public class TelaLogin extends JFrame {

    private JTextField txtLogin;
    private JPasswordField txtSenha;
    private JButton btnLogin;

    public TelaLogin() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Login do Sistema");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // Painel principal com BoxLayout para organização vertical
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Campo Login
        JPanel loginPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        loginPanel.add(new JLabel("Login:"));
        txtLogin = new JTextField(20);
        loginPanel.add(txtLogin);

        JPanel senhaPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        senhaPanel.add(new JLabel("Senha:"));
        txtSenha = new JPasswordField(20);
        senhaPanel.add(txtSenha);

        btnLogin = new JButton("Entrar");
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(loginPanel);
        panel.add(senhaPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(btnLogin);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(panel);
        add(centerPanel, BorderLayout.CENTER);

        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                realizarLogin();
            }
        });
        
        txtSenha.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                realizarLogin();
            }
        });
    }

    private void realizarLogin() {
        String login = txtLogin.getText();
        String senha = new String(txtSenha.getPassword());

        if (login.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.", "Erro de Login", JOptionPane.WARNING_MESSAGE);
            return;
        }

        UsuarioDAO dao = new UsuarioDAO();
        try {
            Usuario usuario = dao.autenticar(login, senha);
            if (usuario != null) {
                JOptionPane.showMessageDialog(this, "Login realizado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                
                // Abre a tela principal
                TelaPrincipal telaPrincipal = new TelaPrincipal(usuario);
                telaPrincipal.setVisible(true);
                
                // Fecha a tela de login
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Login ou senha inválidos.", "Erro de Login", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao acessar o banco de dados: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}
