package br.com.adriano.sistemabancario.exception;

public class SaldoInsuficienteException extends OperacaoBancariaException{
    public SaldoInsuficienteException(double valor, double saldoAtual) {
        super("Operação não realizada! Saldo Insuficiente: " + saldoAtual + " ||" + " Valor solicitado: " + valor);
    }
}
