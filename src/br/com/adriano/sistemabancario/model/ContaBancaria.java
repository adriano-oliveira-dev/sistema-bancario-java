package br.com.adriano.sistemabancario.model;

import br.com.adriano.sistemabancario.exception.OperacaoBancariaException;
import br.com.adriano.sistemabancario.exception.SaldoInsuficienteException;

public class ContaBancaria {
    private final String numero;
    private final String titular;
    private double saldo;

    public ContaBancaria(String numero, String titular, double saldoInicial) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) throws OperacaoBancariaException {
        validarValor(valor);
        saldo += valor;
    }

    public void sacar(double valor) throws OperacaoBancariaException {
        validarValor(valor);

        if (valor > saldo) {
            throw new SaldoInsuficienteException(saldo, valor);
        }

        saldo -= valor;
    }

    public double getSaldo() {
        return saldo;
    }

    private void validarValor(double valor) throws OperacaoBancariaException {
        if (valor <= 0) {
            throw new OperacaoBancariaException("O valor da operação deve ser maior que zero.");
        }
    }

    @Override
    public String toString() {
        return "ContaBancaria{" +
                "numero='" + numero + "'" +
                ", titular='" + titular + "'" +
                ", saldo=" + saldo +
                '}';
    }
}
