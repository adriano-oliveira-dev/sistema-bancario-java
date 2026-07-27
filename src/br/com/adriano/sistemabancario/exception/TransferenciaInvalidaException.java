package br.com.adriano.sistemabancario.exception;

public class TransferenciaInvalidaException extends OperacaoBancariaException{
    public TransferenciaInvalidaException() {
        super("Erro, a conta destino não é uma conta válida");
    }
}
