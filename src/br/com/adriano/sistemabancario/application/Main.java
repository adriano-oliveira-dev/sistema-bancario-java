package br.com.adriano.sistemabancario.application;

import br.com.adriano.sistemabancario.exception.OperacaoBancariaException;
import br.com.adriano.sistemabancario.model.ContaBancaria;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria(1,"Adriano",1000,true);
        ContaBancaria conta2 = new ContaBancaria(2,"Adriana",1000,true);

    try{
        conta1.depositar(200);
    }catch (OperacaoBancariaException exception){
        System.out.println(exception.getMessage());

    }

        conta1.consultarSaldo();
    }


}
