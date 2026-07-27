package br.com.adriano.sistemabancario.application;

import br.com.adriano.sistemabancario.exception.OperacaoBancariaException;
import br.com.adriano.sistemabancario.model.ContaBancaria;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria(1, "Adriano", 1000, true);
        ContaBancaria conta2 = new ContaBancaria(2, "Adriana", 150, false);


        try {

            conta1.transferir(conta2, 200);
        } catch (OperacaoBancariaException exception) {
            System.out.println(exception.getMessage());
        }
        conta2.ativar();

        try {
            conta1.transferir(conta2, 200);
            System.out.println(" operação efetuada com Sucesso");
        } catch (OperacaoBancariaException exception) {
            System.out.println(exception.getMessage());
        }


        try {

            conta1.transferir(conta1, 200);
        } catch (OperacaoBancariaException exception) {
            System.out.println(exception.getMessage());
        }
        try {

            conta1.transferir(null, 200);
        } catch (OperacaoBancariaException exception) {
            System.out.println(exception.getMessage());
        }

        conta1.consultarSaldo();
        conta2.consultarSaldo();

        try {

            conta1.transferir(conta2, 1100);
        } catch (OperacaoBancariaException exception) {
            System.out.println(exception.getMessage());
        }

        conta1.consultarSaldo();
        conta2.consultarSaldo();

        try {

            conta1.transferir(conta2, -200);
        } catch (OperacaoBancariaException exception) {
            System.out.println(exception.getMessage());
        }

        conta1.consultarSaldo();
        conta2.consultarSaldo();

        try {

            conta1.transferir(conta2, 0);
        } catch (OperacaoBancariaException exception) {
            System.out.println(exception.getMessage());
        }

        conta1.consultarSaldo();
        conta2.consultarSaldo();

        conta2.desativar();

        try {

            conta1.transferir(conta2, 200);
        } catch (OperacaoBancariaException exception) {
            System.out.println(exception.getMessage());
        }

        conta1.consultarSaldo();
        conta2.consultarSaldo();


    }
}
