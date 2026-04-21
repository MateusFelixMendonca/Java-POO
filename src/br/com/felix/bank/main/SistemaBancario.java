package br.com.felix.bank.main;

import br.com.felix.bank.exceptions.InsuficientFounds;
import br.com.felix.bank.model.Conta;
import br.com.felix.bank.model.ContaCorrente;
import br.com.felix.bank.model.ContaPoupanca;
import br.com.felix.bank.model.Tributavel;

public class SistemaBancario {

    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente();
        cc.depositar(100.0);

        ContaPoupanca cp = new ContaPoupanca();
        cp.depositar(100.0);

        try {
            System.out.println("--- Operações Iniciais ---");
            
            // Polimorfismo: chamando o sacar que possui regra de taxa na CC
            cc.sacar(10.0); 
            System.out.println("Saldo Conta Corrente (pós taxa de 0.20): R$ " + cc.getSaldo());

            cp.sacar(10.0);
            System.out.println("Saldo Conta Poupança: R$ " + cp.getSaldo());

            // Exemplo de polimorfismo com método genérico
            System.out.println("\n--- Exibição via Polimorfismo ---");
            exibirDadosConta(cc);
            exibirDadosConta(cp);

            // Exemplo de uso da Interface Tributável
            System.out.println("\n--- Impostos ---");
            calcularImposto(cc);

            // Testando a Exception personalizada
            System.out.println("\n--- Testando Erro de Saldo ---");
            cc.sacar(500.0);

        } catch (InsuficientFounds e) {
            System.err.println("Erro na operação: " + e.getMessage());
        }
    }

    /**
     * Demonstra polimorfismo: o método aceita qualquer objeto que herde de Conta.
     */
    public static void exibirDadosConta(Conta conta) {
        System.out.println("Saldo consolidado: R$ " + conta.getSaldo());
    }

    /**
     * Demonstra polimorfismo com interface: aceita qualquer objeto que implemente Tributavel.
     */
    public static void calcularImposto(Tributavel t) {
        System.out.println("O imposto calculado é: R$ " + t.calculatetax());
    }
}