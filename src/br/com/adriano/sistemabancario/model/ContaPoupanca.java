package br.com.adriano.sistemabancario.model;

import br.com.adriano.sistemabancario.exception.OperacaoBancariaException;

public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(int numero, String titular, double saldo, boolean ativa, double taxaRendimento) {
        super(numero, titular, saldo, ativa);
        this.taxaRendimento = taxaRendimento;
    }

    public void aplicarRendimento() throws OperacaoBancariaException {
        double saldo = consultarSaldo();
        double valorRendimento = saldo * taxaRendimento;
        depositar(valorRendimento);
    }
}
