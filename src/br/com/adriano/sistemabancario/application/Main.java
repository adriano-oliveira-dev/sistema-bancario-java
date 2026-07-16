package br.com.adriano.sistemabancario.application;

import br.com.adriano.sistemabancario.exception.OperacaoBancariaException;
import br.com.adriano.sistemabancario.model.ContaBancaria;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("001", "Adriano Oliveira", 1_000.00);

        try {
            conta.depositar(250.00);
            conta.sacar(1_500.00);
        } catch (OperacaoBancariaException exception) {
            System.out.println("Não foi possível concluir a operação: " + exception.getMessage());
        }

        System.out.println(conta);
    }
}
