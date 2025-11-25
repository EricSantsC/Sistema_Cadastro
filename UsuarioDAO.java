package com.avaliacao.dao;

import com.avaliacao.model.Perfil;
import com.avaliacao.model.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public Usuario autenticar(String login, String senha) throws SQLException {
        String sql = "SELECT u.id, u.nome, u.login, u.senha, p.id as perfil_id, p.nome as perfil_nome, p.descricao as perfil_descricao " +
                     "FROM usuario u JOIN perfil p ON u.perfil_id = p.id " +
                     "WHERE u.login = ? AND u.senha = ?";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Usuario usuario = null;
        try {
            conn = Conexao.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, login);
            stmt.setString(2, senha); 
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setLogin(rs.getString("login"));
                usuario.setSenha(rs.getString("senha"));
                
                Perfil perfil = new Perfil(
                    rs.getInt("perfil_id"),
                    rs.getString("perfil_nome"),
                    rs.getString("perfil_descricao")
                );
                usuario.setPerfil(perfil);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            Conexao.closeConnection(conn);
        }
        return usuario;
    }

    public void incluir(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO usuario (nome, login, senha, perfil_id) VALUES (?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement stmt = null;
        try {
            conn = Conexao.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getLogin());
            stmt.setString(3, usuario.getSenha());
            stmt.setInt(4, usuario.getPerfil().getId());
            stmt.executeUpdate();
        } finally {
            if (stmt != null) stmt.close();
            Conexao.closeConnection(conn);
        }
    }

    public void editar(Usuario usuario) throws SQLException {
        String sql = "UPDATE usuario SET nome = ?, login = ?, senha = ?, perfil_id = ? WHERE id = ?";
        Connection conn = null;
        PreparedStatement stmt = null;
        try {
            conn = Conexao.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getLogin());
            stmt.setString(3, usuario.getSenha());
            stmt.setInt(4, usuario.getPerfil().getId());
            stmt.setInt(5, usuario.getId());
            stmt.executeUpdate();
        } finally {
            if (stmt != null) stmt.close();
            Conexao.closeConnection(conn);
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM usuario WHERE id = ?";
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

    public List<Usuario> listar() throws SQLException {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT u.id, u.nome, u.login, u.senha, p.id as perfil_id, p.nome as perfil_nome, p.descricao as perfil_descricao " +
                     "FROM usuario u JOIN perfil p ON u.perfil_id = p.id ORDER BY u.nome";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = Conexao.getConnection();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            while (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setLogin(rs.getString("login"));
                usuario.setSenha(rs.getString("senha"));
                
                Perfil perfil = new Perfil(
                    rs.getInt("perfil_id"),
                    rs.getString("perfil_nome"),
                    rs.getString("perfil_descricao")
                );
                usuario.setPerfil(perfil);
                usuarios.add(usuario);
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            Conexao.closeConnection(conn);
        }
        return usuarios;
    }
}
