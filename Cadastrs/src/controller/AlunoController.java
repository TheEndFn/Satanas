package controller;

import java.sql.*;
import model.Aluno;
import model.Conexao;
import java.util.Random;

public class AlunoController {

    public void salvarAluno(String cpf, String nome, int idade) {
        Connection con = Conexao.Conectar();
        if (con == null) return;

        String sql = "INSERT INTO Cadastro (cpf, nome, idade, ra) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, cpf);
            ps.setString(2, nome);
            ps.setInt(3, idade);
            ps.setString(4, gerarRA());

            ps.executeUpdate();
            System.out.println("Aluno cadastrado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao salvar aluno: " + e.getMessage());
        }
    }

    private String gerarRA() {
        Random random = new Random();
        return "RA" + (10000 + random.nextInt(90000));
    }
}