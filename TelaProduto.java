package com.avaliacao.view;

import com.avaliacao.dao.ProdutoDAO;
import com.avaliacao.model.Produto;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;

public class TelaProduto extends JFrame {

    private JTextField txtId, txtNome, txtDescricao, txtPreco, txtEstoque;
    private JButton btnIncluir, btnEditar, btnExcluir, btnLimpar;
    private JTable tabelaProdutos;
    private DefaultTableModel tableModel;
    private ProdutoDAO produtoDAO;

    public TelaProduto() {
        produtoDAO = new ProdutoDAO();
        initComponents();
        carregarTabela();
    }

    private void initComponents() {
        setTitle("Cadastro de Produtos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        
        // Painel de Formulário
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        txtId = new JTextField(5);
        txtId.setEditable(false);
        txtNome = new JTextField(20);
        txtDescricao = new JTextField(20);
        txtPreco = new JTextField(20);
        txtEstoque = new JTextField(20);

        formPanel.add(new JLabel("ID:"));
        formPanel.add(txtId);
        formPanel.add(new JLabel("Nome:"));
        formPanel.add(txtNome);
        formPanel.add(new JLabel("Descrição:"));
        formPanel.add(txtDescricao);
        formPanel.add(new JLabel("Preço:"));
        formPanel.add(txtPreco);
        formPanel.add(new JLabel("Estoque:"));
        formPanel.add(txtEstoque);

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

        // Tabela
        tableModel = new DefaultTableModel(new Object[]{"ID", "Nome", "Descrição", "Preço", "Estoque"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaProdutos = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tabelaProdutos);

        // Adiciona componentes ao Frame
        add(formPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Configurações finais
        // pack();
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        // setLocationRelativeTo(null);

        // Ajuste de largura das colunas para melhor visualização
        tabelaProdutos.getColumnModel().getColumn(0).setPreferredWidth(50); // ID
        tabelaProdutos.getColumnModel().getColumn(1).setPreferredWidth(150); // Nome
        tabelaProdutos.getColumnModel().getColumn(2).setPreferredWidth(300); // Descrição
        tabelaProdutos.getColumnModel().getColumn(3).setPreferredWidth(100); // Preço
        tabelaProdutos.getColumnModel().getColumn(4).setPreferredWidth(100); // Estoque

        // Centraliza o texto da coluna Preço (índice 3)
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        tabelaProdutos.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
        
        // Adiciona Listeners
        

        btnIncluir.addActionListener(e -> incluirProduto());
        btnEditar.addActionListener(e -> editarProduto());
        btnExcluir.addActionListener(e -> excluirProduto());
        btnLimpar.addActionListener(e -> limparCampos());
        tabelaProdutos.getSelectionModel().addListSelectionListener(e -> preencherFormulario());
    }

    private void carregarTabela() {
        tableModel.setRowCount(0); // Limpa a tabela
        try {
            List<Produto> produtos = produtoDAO.listar();
            for (Produto p : produtos) {
                tableModel.addRow(new Object[]{p.getId(), p.getNome(), p.getDescricao(), p.getPreco(), p.getEstoque()});
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar produtos: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void incluirProduto() {
        if (txtNome.getText().isEmpty() || txtPreco.getText().isEmpty() || txtEstoque.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha os campos Nome, Preço e Estoque.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            Produto produto = new Produto();
            produto.setNome(txtNome.getText());
            produto.setDescricao(txtDescricao.getText());
            produto.setPreco(new BigDecimal(txtPreco.getText().replace(",", ".")));
            produto.setEstoque(Integer.parseInt(txtEstoque.getText()));

            produtoDAO.incluir(produto);
            JOptionPane.showMessageDialog(this, "Produto incluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            limparCampos();
            carregarTabela();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Preço e Estoque devem ser números válidos.", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao incluir produto: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editarProduto() {
        if (txtId.getText().isEmpty() || txtNome.getText().isEmpty() || txtPreco.getText().isEmpty() || txtEstoque.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um produto e preencha os campos.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            Produto produto = new Produto();
            produto.setId(Integer.parseInt(txtId.getText()));
            produto.setNome(txtNome.getText());
            produto.setDescricao(txtDescricao.getText());
            produto.setPreco(new BigDecimal(txtPreco.getText().replace(",", ".")));
            produto.setEstoque(Integer.parseInt(txtEstoque.getText()));

            produtoDAO.editar(produto);
            JOptionPane.showMessageDialog(this, "Produto editado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            limparCampos();
            carregarTabela();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Preço e Estoque devem ser números válidos.", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao editar produto: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void excluirProduto() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um produto para excluir.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir este produto?", "Confirmação", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                produtoDAO.excluir(Integer.parseInt(txtId.getText()));
                JOptionPane.showMessageDialog(this, "Produto excluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                limparCampos();
                carregarTabela();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao excluir produto: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void preencherFormulario() {
        int linha = tabelaProdutos.getSelectedRow();
        if (linha != -1) {
            try {
                int id = (int) tableModel.getValueAt(linha, 0);
                List<Produto> produtos = produtoDAO.listar();
                Produto produtoSelecionado = produtos.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
                
                if (produtoSelecionado != null) {
                    txtId.setText(String.valueOf(produtoSelecionado.getId()));
                    txtNome.setText(produtoSelecionado.getNome());
                    txtDescricao.setText(produtoSelecionado.getDescricao());
                    txtPreco.setText(produtoSelecionado.getPreco().toString());
                    txtEstoque.setText(String.valueOf(produtoSelecionado.getEstoque()));
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao buscar detalhes do produto: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void limparCampos() {
        txtId.setText("");
        txtNome.setText("");
        txtDescricao.setText("");
        txtPreco.setText("");
        txtEstoque.setText("");
        tabelaProdutos.clearSelection();
    }
}