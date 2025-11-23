package br.com.fiap.NextStep.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import br.com.fiap.NextStep.model.Usuario;


public class UsuarioDAO {

    private Connection connection;

    public UsuarioDAO() {
        this.connection = ConnectionFactory.getConnection();
    }

    // Método INSERT (Create)
    public void insert(Usuario usuario) {
        String sql = "INSERT INTO T_GS_USUARIO (nm_usuario, ds_email, ds_senha, dt_nascimento) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNmUsuario());
            stmt.setString(2, usuario.getDsEmail());
            stmt.setString(3, usuario.getDsSenha());
            stmt.setDate(4, (usuario.getDtNascimento() != null) ? Date.valueOf(usuario.getDtNascimento()) : null);

            stmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao inserir usuário: " + e.getMessage());
        } finally {
            try {
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // Método SELECT ALL (Read)
    public List<Usuario> findAll() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM T_GS_USUARIO ORDER BY id_usuario";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("id_usuario"));
                usuario.setNmUsuario(rs.getString("nm_usuario"));
                usuario.setDsEmail(rs.getString("ds_email"));

                usuario.setDsSenha(rs.getString("ds_senha"));
                Date dtNascimento = rs.getDate("dt_nascimento");
                if (dtNascimento != null) {
                    usuario.setDtNascimento(dtNascimento.toLocalDate());
                }
                usuarios.add(usuario);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar todos os usuários: " + e.getMessage());
        } finally {
            try {
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return usuarios;
    }


    public Usuario findById(int id) {
        Usuario usuario = null;
        String sql = "SELECT * FROM T_GS_USUARIO WHERE id_usuario = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario();
                    usuario.setIdUsuario(rs.getInt("id_usuario"));
                    usuario.setNmUsuario(rs.getString("nm_usuario"));
                    usuario.setDsEmail(rs.getString("ds_email"));
                    usuario.setDsSenha(rs.getString("ds_senha"));
                    Date dtNascimento = rs.getDate("dt_nascimento");
                    if (dtNascimento != null) {
                        usuario.setDtNascimento(dtNascimento.toLocalDate());
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar usuário por ID: " + e.getMessage());
        } finally {
            try {
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return usuario;
    }


    public void update(Usuario usuario) {
        String sql = "UPDATE T_GS_USUARIO SET nm_usuario = ?, ds_email = ?, ds_senha = ?, dt_nascimento = ? WHERE id_usuario = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNmUsuario());
            stmt.setString(2, usuario.getDsEmail());
            stmt.setString(3, usuario.getDsSenha());
            stmt.setDate(4, (usuario.getDtNascimento() != null) ? Date.valueOf(usuario.getDtNascimento()) : null);
            stmt.setInt(5, usuario.getIdUsuario());

            stmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar usuário: " + e.getMessage());
        } finally {
            try {
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }


    public void delete(int id) {
        String sql = "DELETE FROM T_GS_USUARIO WHERE id_usuario = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao deletar usuário: " + e.getMessage());
        } finally {
            try {
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}