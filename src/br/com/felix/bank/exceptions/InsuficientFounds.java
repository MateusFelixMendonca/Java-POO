package br.com.felix.bank.exceptions;

public class InsuficientFounds extends Exception{
    public InsuficientFounds(String message){
        super(message);
    }
}