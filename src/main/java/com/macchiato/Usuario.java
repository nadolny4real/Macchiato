
package com.macchiato;

import java.math.BigDecimal;
import java.math.RoundingMode;


public class Usuario {
    private String nome;
    private boolean status;
    private BigDecimal saldo;
    public Usuario(String nome, boolean status, BigDecimal saldo){
        this.nome = nome;
        this.status = status;
        this.saldo = saldo;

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
}
