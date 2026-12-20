package com.macchiato;

import java.math.BigDecimal;

public class Usuario {
    private String login;
    private String senha;
    private BigDecimal saldo;

    public Usuario(String login, String senha, BigDecimal saldo) {
        this.login = login;
        this.senha = senha;
        this.saldo = saldo;
    }

    public String getLogin() {
        return this.login;
    }

    public BigDecimal getSaldo() {
        return this.saldo;
    }

    public boolean verificaSenha(String senhaDigitada) {
        if (senhaDigitada == null || this.senha == null) {
            return false;
        }
        return this.senha.equals(senhaDigitada);
    }
}
