package br.com.adriano.sistemabancario.application;

import br.com.adriano.sistemabancario.exception.OperacaoBancariaException;
import br.com.adriano.sistemabancario.model.ContaBancaria;

public class Main {
    public static void main(String[] args) {
        ContaBancaria contaBancaria1 = new ContaBancaria(1, "Adriano", 1000, true);
        ContaBancaria contaBancaria2 = new ContaBancaria(2, "Adriana", 1000, true);

        try {
            contaBancaria1.transferir(contaBancaria2, 200);
        } catch (OperacaoBancariaException exception) {
            System.out.println(exception.getMessage());
        }
        System.out.println("extrato 1");
        contaBancaria1.exibirExtrato();

        try {
            contaBancaria1.transferir(contaBancaria1, 200);
        } catch (OperacaoBancariaException exception) {
            System.out.println(exception.getMessage());
        }
        System.out.println("extrato 1");
        contaBancaria1.exibirExtrato();
        System.out.println("extrato 2");
        contaBancaria2.exibirExtrato();

    }
}
