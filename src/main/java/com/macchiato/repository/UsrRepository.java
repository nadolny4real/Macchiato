package com.macchiato.repository;

import com.macchiato.Usuario;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsrRepository {
  public static Usuario buscarLogin(String login) throws SQLException {

    String sql = "SELECT login, senha, saldo FROM usuarios WHERE login = ?";
    try (Connection conexao = ConnectionFactory.getConnection();
        PreparedStatement consulta = conexao.prepareStatement(sql)) {

      consulta.setString(1, login);
      ResultSet resultado = consulta.executeQuery();
      if (resultado.next()) {
        String loginEncontrado = resultado.getString("login");
        String senhaEncontrada = resultado.getString("senha");
        BigDecimal saldoEncontrado = new BigDecimal(resultado.getString("saldo"));
      } else {

      }
    }
  }

  public static void cadastrar(String login, String senha) throws SQLException {}

  public static void atualizarLogin(String newlogin) throws SQLException {}

  public static void atualizarSenha(String newSenha) throws SQLException {}

  public static void atualizarSaldo(String quantidade) throws SQLException {}
}
