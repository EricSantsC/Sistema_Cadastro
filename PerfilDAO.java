package com.avaliacao.dao;

import com.avaliacao.model.Perfil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PerfilDAO {

    public void incluir(Perfil perfil) throws SQLException {
        String sql = "INSERT INTO perfil (nome, descricao) VALUES (?, ?)";
        Connection conn = null;
        PreparedStatement stmt = null;
        try {
            conn = Conexao.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, perfil.getNome());
            stmt.setString(2, perfil.getDescricao());
            stmt.executeUpdate();
        } finally {
            if (stmt != null) stmt.close();
            Conexao.closeConnection(conn);
        }
    }

    public void editar(Perfil perfil) throws SQLException {
        String sql = "UPDATE perfil SET nome = ?, descricao = ? WHERE id = ?";
        Connection conn = null;
        PreparedStatement stmt = null;
        try {
            conn = Conexao.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, perfil.getNome());
            stmt.setString(2, perfil.getDescricao());
            stmt.setInt(3, perfil.getId());
            stmt.executeUpdate();
        } finally {
            if (stmt != null) stmt.close();
            Conexao.closeConnection(conn);
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM perfil WHERE id = ?";
        Connection conn = null;
        PreparedStatement stmt = null;
        try {
            conn = Conexao.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } finally {
            if (stmt != null) stmt.close();
            Conexao.closeConnection(conn);
        }
    }

    public List<Perfil> listar() throws SQLException {
        List<Perfil> perfis = new ArrayList<>();
        String sql = "SELECT id, nome, descricao FROM perfil ORDER BY nome";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = Conexao.getConnection();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            while (rs.next()) {
                Perfil perfil = new Perfil();
                perfil.setId(rs.getInt("id"));
                perfil.setNome(rs.getString("nome"));
                perfil.setDescricao(rs.getString("descricao"));
                perfis.add(perfil);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            Conexao.closeConnection(conn);
        }
        return perfis;
    }
    
    public Perfil buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, descricao FROM perfil WHERE id = ?";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Perfil perfil = null;
        try {
            conn = Conexao.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
            if (rs.next()) {
                perfil = new Perfil();
                perfil.setId(rs.getInt("id"));
                perfil.setNome(rs.getString("nome"));
                perfil.setDescricao(rs.getString("descricao"));
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            Conexao.closeConnection(conn);
        }
        return perfil;
    }
}
