package br.com.adriano.sistemabancario.exception;

public class SaldoInsuficienteException extends OperacaoBancariaException {
    public SaldoInsuficienteException(double saldoAtual, double valorSaque) {
        super("Saldo insuficiente. Saldo atual: R$ " + saldoAtual
                + ", valor solicitado: R$ " + valorSaque);
    }
}
