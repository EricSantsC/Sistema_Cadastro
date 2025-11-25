package com.avaliacao.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javax.swing.JOptionPane;

public class Conexao {

    // Configurações do Banco de Dados
    private static final String URL = "jdbc:mysql://localhost:3306/avaliacao_db?useTimezone=true&serverTimezone=UTC";
    private static final String USER = "root"; // Altere para seu usuário
    private static final String PASSWORD = ""; // Altere para sua senha

    /**
     * Estabelece a conexão com o banco de dados.
     * @return Objeto Connection se a conexão for bem-sucedida, ou null em caso de falha.
     */
    public static Connection getConnection() {
        try {
            // O driver é carregado automaticamente no JDBC 4.0+, mas esta linha garante
            // Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao conectar ao banco de dados: " + e.getMessage(), "Erro de Conexão", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Fecha a conexão com o banco de dados.
     * @param conn A conexão a ser fechada.
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
