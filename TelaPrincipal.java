package com.avaliacao.view;

import com.avaliacao.model.Usuario;
import java.awt.*;
import javax.swing.*;

public class TelaPrincipal extends JFrame {

    private Usuario usuarioLogado;
    private JButton btnCadastroPerfil;
    private JButton btnCadastroUsuario;
    private JButton btnCadastroProduto;
    private JButton btnLogout; 
    private JLabel lblUsuario;

    public TelaPrincipal(Usuario usuario) {
        this.usuarioLogado = usuario;
        initComponents();
    }

    private void initComponents() {
        setTitle("Sistema de Cadastro - Principal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
                
        boolean isAdmin = usuarioLogado.getPerfil().getNome().equalsIgnoreCase("Administrador");
        btnCadastroPerfil = new JButton("Cadastro de Perfis");
        btnCadastroUsuario = new JButton("Cadastro de Usuários");
        btnCadastroProduto = new JButton("Cadastro de Produtos");
        btnLogout = new JButton("Sair (Logout)"); 
        
        btnCadastroPerfil.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnCadastroUsuario.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnCadastroProduto.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogout.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        if (!isAdmin) {
            btnCadastroPerfil.setEnabled(false);
            btnCadastroUsuario.setEnabled(false);
        }

        buttonPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        buttonPanel.add(btnCadastroPerfil);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        buttonPanel.add(btnCadastroUsuario);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        buttonPanel.add(btnCadastroProduto);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        buttonPanel.add(btnLogout); 
        
        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        lblUsuario = new JLabel("Usuário: " + usuarioLogado.getNome() + " | Perfil: " + usuarioLogado.getPerfil().getNome());
        statusPanel.add(lblUsuario);
        mainPanel.add(statusPanel, BorderLayout.NORTH);
        
        btnCadastroPerfil.addActionListener(e -> new TelaPerfil(usuarioLogado.getPerfil().getNome()).setVisible(true));
        
        btnCadastroUsuario.addActionListener(e -> new TelaUsuario(usuarioLogado.getPerfil().getNome()).setVisible(true));
        
        btnCadastroProduto.addActionListener(e -> new TelaProduto().setVisible(true));
        
        btnLogout.addActionListener(e -> {
            this.dispose();
            new TelaLogin().setVisible(true); 
        });

        add(mainPanel);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }
}