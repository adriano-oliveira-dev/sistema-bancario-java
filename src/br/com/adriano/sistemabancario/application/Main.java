package br.com.adriano.sistemabancario.application;

import br.com.adriano.sistemabancario.exception.OperacaoBancariaException;
import br.com.adriano.sistemabancario.model.ContaBancaria;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria(1, "Adriano", 1000, false);

        try{
            conta1.sacar(100);
        }catch (OperacaoBancariaException exception){
            System.out.println(exception.getMessage());
        }

        conta1.ativar();

        try{
            conta1.sacar(2000);
        }catch (OperacaoBancariaException exception){
            System.out.println(exception.getMessage());
        }

        conta1.consultarSaldo();

    }
}
