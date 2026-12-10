package br.com.quizforca.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/quizforca";

    private static final String USUARIO = "postgres";

    public static Connection conectar() throws SQLException {

        String senha = System.getenv("DB_PASSWORD");

        return DriverManager.getConnection(
                URL,
                USUARIO,
                senha
        );
    }
}
