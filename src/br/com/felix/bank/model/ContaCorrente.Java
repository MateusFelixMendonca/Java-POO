package br.com.felix.bank.model;

import br.com.felix.bank.model.exceptions.InsuficientFounds;

public class ContaCorrente extends Conta implements Tributavel{
    @Override
    public void sacar(double valor) throws InsuficientFounds{
        double valorComTaxa = valor + 0.20; //20 Centavos por saque
        super.sacar(valorComTaxa);
    }

    @Override
    public double calculatetax(){
        return this.saldo * 0.01;
    }
}