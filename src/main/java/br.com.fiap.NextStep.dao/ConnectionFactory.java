package br.com.fiap.NextStep.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class ConnectionFactory {

    public static Connection getConnection() {

        try {

            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection connection = DriverManager.getConnection(
                    "jdbc:oracle:thin:@oracle.fiap.com.br:1521:ORCL",
                    "rm566058",
                    "221106"
            );

            return connection;

        } catch (SQLException e) {
            System.err.println("Erro ao conectar ao banco de dados (SQLException): " + e.getMessage());
            throw new RuntimeException("Falha ao obter conexão com o banco", e);
        } catch (ClassNotFoundException e) {
            System.err.println("Driver Oracle JDBC não encontrado (ClassNotFoundException): " + e.getMessage());
            throw new RuntimeException("Driver JDBC não encontrado", e);
        }
    }
}