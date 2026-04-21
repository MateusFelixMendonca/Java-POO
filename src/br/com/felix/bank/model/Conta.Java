package br.com.felix.bank.model;

import br.com.felix.bank.exceptions.InsuficientFounds;

public abstract class Conta{
    protected double saldo;

    public void depositar(double valor){
        this.saldo += valor;
    }

    public void sacar(double valor) throws InsuficientFounds{
        if(this.saldo < valor){ //Apesar do this ser opcional, optei pelo uso
            throw new InsuficientFounds("Insufficient funds!! You only have R$ "
             + this.saldo + " available");
        }
        this.saldo -= valor;
    }

    public double getSaldo(){
        return this.saldo;
    }
}