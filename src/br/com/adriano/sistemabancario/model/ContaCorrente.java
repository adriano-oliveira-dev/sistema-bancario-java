package br.com.adriano.sistemabancario.model;

import br.com.adriano.sistemabancario.exception.OperacaoBancariaException;

public class ContaCorrente extends ContaBancaria{
    private double taxaSaque;

    public ContaCorrente(int numero, String titular, double saldo, boolean ativa, double taxaSaque) {
        super(numero, titular, saldo, ativa);
        this.taxaSaque = taxaSaque;

    }

    @Override
    public void sacar(double valor) throws OperacaoBancariaException {
        double valorTotal = valor + valor * taxaSaque;
        super.sacar(valorTotal);


    }
}
