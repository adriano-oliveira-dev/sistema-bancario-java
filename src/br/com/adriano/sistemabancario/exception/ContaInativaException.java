package br.com.adriano.sistemabancario.exception;

public class ContaInativaException extends OperacaoBancariaException{
    public ContaInativaException(String titular, int numero ) {
        super("Operação não efetuada! A conta do titular: "+titular+" de número: "+numero+", está inativa");
    }
}
