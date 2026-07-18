package br.com.adriano.sistemabancario.exception;

public class ValorInvalidoException extends OperacaoBancariaException{
    public ValorInvalidoException(double valor) {
        super("Operação não realizada! "+valor + " não é um valor valido");

    }
}
