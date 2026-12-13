
package com.macchiato;

import java.math.BigDecimal;
import java.math.RoundingMode;


public class Usuario {
    private String nome;
    private boolean status;
    private BigDecimal saldo;
    private String senha;
    public Usuario(String nome, boolean status, BigDecimal saldo, String senha){
        this.nome = nome;
        this.status = status;
        this.saldo = saldo;
        this.senha = senha;
    }

    public String getName(){
        return this.nome;
    }
    public Boolean getStatus(){
        return this.status;
    }
    public BigDecimal getSaldo(){
        return this.saldo;
    }
    public boolean verificaSenha(String senhaDigitada){
        if(senhaDigitada == null || this.senha == null){
            return false;
        }
        return this.senha.equals(senhaDigitada);
            
    }
}
