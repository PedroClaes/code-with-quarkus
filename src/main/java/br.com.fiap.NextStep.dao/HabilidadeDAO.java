package br.com.fiap.NextStep.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import br.com.fiap.NextStep.model.Habilidade;


public class HabilidadeDAO {

    private Connection connection;

    public HabilidadeDAO() {
        this.connection = ConnectionFactory.getConnection();
    }


    public List<Habilidade> findAll() {
        List<Habilidade> habilidades = new ArrayList<>();
        String sql = "SELECT * FROM T_GS_HABILIDADE ORDER BY id_habilidade";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Habilidade habilidade = new Habilidade();
                habilidade.setIdHabilidade(rs.getInt("id_habilidade"));
                habilidade.setNmHabilidade(rs.getString("nm_habilidade"));
                habilidade.setDsCategoria(rs.getString("ds_categoria"));
                habilidade.setDsDescricao(rs.getString("ds_descricao"));
                habilidades.add(habilidade);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar todas as habilidades: " + e.getMessage());
        } finally {
            try {
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return habilidades;
    }
}