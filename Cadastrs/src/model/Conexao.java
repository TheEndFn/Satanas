package model;

import java.sql.*;


public class Conexao {
    private static final String URL = "jdbc:mysql://localhost:3306/EscolaDB";
    private static final String USER = "root"; // troque se necessário
    private static final String SENHA = "12340987"; // troque se necessário

    public static Connection Conectar() {
        try {
            Connection conexão = DriverManager.getConnection(URL,USER,SENHA);
            return conexão;
        } catch (SQLException e) {
            System.out.println("Erro na conexão: " + e.getMessage());
            return null;
        }
    }
}