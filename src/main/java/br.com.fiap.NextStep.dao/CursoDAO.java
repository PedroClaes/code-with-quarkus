package br.com.fiap.NextStep.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import br.com.fiap.NextStep.model.Curso;

public class CursoDAO {

    private Connection connection;

    public CursoDAO() {
        this.connection = ConnectionFactory.getConnection();
    }

    public List<Curso> findAll() {
        List<Curso> cursos = new ArrayList<>();
        String sql = "SELECT * FROM T_GS_CURSO ORDER BY id_curso";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Curso curso = new Curso();
                curso.setIdCurso(rs.getInt("id_curso"));
                curso.setNmCurso(rs.getString("nm_curso"));
                curso.setDsPlataforma(rs.getString("ds_plataforma"));
                curso.setDsLink(rs.getString("ds_link"));
                curso.setVlCurso(rs.getDouble("vl_curso"));
                curso.setQtHoras(rs.getInt("qt_horas"));
                cursos.add(curso);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar: " + e.getMessage());
        }
        return cursos;
    }

    public Curso findById(int id) {
        String sql = "SELECT * FROM T_GS_CURSO WHERE id_curso = ?";
        Curso curso = null;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    curso = new Curso();
                    curso.setIdCurso(rs.getInt("id_curso"));
                    curso.setNmCurso(rs.getString("nm_curso"));
                    curso.setDsPlataforma(rs.getString("ds_plataforma"));
                    curso.setDsLink(rs.getString("ds_link"));
                    curso.setVlCurso(rs.getDouble("vl_curso"));
                    curso.setQtHoras(rs.getInt("qt_horas"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar por ID: " + e.getMessage());
        }
        return curso;
    }

    public void gravar(Curso curso) {

        String sql = "INSERT INTO T_GS_CURSO (nm_curso, ds_plataforma, ds_link, vl_curso, qt_horas) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, curso.getNmCurso());
            stmt.setString(2, curso.getDsPlataforma());
            stmt.setString(3, curso.getDsLink());
            stmt.setDouble(4, curso.getVlCurso());
            stmt.setInt(5, curso.getQtHoras());
            stmt.execute();
        } catch (SQLException e) {
            System.err.println("Erro ao gravar: " + e.getMessage());
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM T_GS_CURSO WHERE id_curso = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.execute();
        } catch (SQLException e) {
            System.err.println("Erro ao deletar: " + e.getMessage());
        }
    }

    public void update(Curso curso) {
        String sql = "UPDATE T_GS_CURSO SET nm_curso=?, ds_plataforma=?, ds_link=?, vl_curso=?, qt_horas=? WHERE id_curso=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, curso.getNmCurso());
            stmt.setString(2, curso.getDsPlataforma());
            stmt.setString(3, curso.getDsLink());
            stmt.setDouble(4, curso.getVlCurso());
            stmt.setInt(5, curso.getQtHoras());
            stmt.setInt(6, curso.getIdCurso());
            stmt.execute();
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar: " + e.getMessage());
        }
    }
}