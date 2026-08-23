package br.com.adriano.sistemabancario.application;

import br.com.adriano.sistemabancario.exception.OperacaoBancariaException;
import br.com.adriano.sistemabancario.model.ContaBancaria;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        ContaBancaria contaBancaria1 = new ContaBancaria(1, "Adriano", 1000, true);
        ContaBancaria contaBancaria2 = new ContaBancaria(2, "Adriana", 1000, true);
        int opcao;

        do {
            System.out.println("=== SISTEMA BÁNCARIO ===");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Transferir");
            System.out.println("4 - Consultar saldo");
            System.out.println("5 - Exibir extrato");
            System.out.println("6 - Ativar conta");
            System.out.println("7 - Desativar conta");
            System.out.println("0 - sair");
            System.out.println("Escolha uma opção!");
            opcao = lerOpcao(scn);
            switch (opcao) {
                case 1:
                    System.out.println("Digite o valor!");
                    double valorDeposito = lerValor(scn);
                    try {
                        contaBancaria1.depositar(valorDeposito);
                        System.out.println("Depósito realizado com sucesso");
                    } catch (OperacaoBancariaException exception) {
                        System.out.println(exception.getMessage());
                    }

                    break;
                case 2:
                    System.out.println("Digite o valor!");
                    double valorSaque = lerValor(scn);
                    try {
                        contaBancaria1.sacar(valorSaque);
                        System.out.println("Saque realizado com sucesso");
                    } catch (OperacaoBancariaException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case 3:
                    System.out.println("Digite o valor!");
                    double valorTransferencia = lerValor(scn);
                    try {
                        contaBancaria1.transferir(contaBancaria2, valorTransferencia);
                        System.out.println("Transferência realizada!");
                    } catch (OperacaoBancariaException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case 4:
                    System.out.println("Conta 1: ");
                    contaBancaria1.consultarSaldo();
                    System.out.println("----------------");
                    System.out.println("Conta 2: ");
                    contaBancaria2.consultarSaldo();

                    break;
                case 5:
                    System.out.println("Extrato conta 1: ");
                    contaBancaria1.exibirExtrato();
                    System.out.println("------------------");
                    System.out.println("Extrato conta 2: ");
                    contaBancaria2.exibirExtrato();
                    break;
                case 6:
                    contaBancaria1.ativar();
                    System.out.println("A conta está ativa!");
                    break;
                case 7:
                    contaBancaria1.desativar();
                    System.out.println("A conta está inativa!");
                    break;
                case 0:
                    System.out.println("Sair");
                    break;
                default:
                    System.out.println("Opção inválida");

            }
        } while (opcao != 0);

        scn.close();
    }

    private static int lerOpcao(Scanner scanner){
        while(!scanner.hasNextInt()){
            System.out.println("Entrada Inválida!");
            scanner.next();
            System.out.println("Escolha uma opção!");
        }
        return scanner.nextInt();
    }
    private static double lerValor(Scanner scanner){
        while(!scanner.hasNextDouble()){
            System.out.println("Entrada Inválida!");
            scanner.next();
            System.out.println("Digite um valor!");
        }
        return scanner.nextDouble();
    }
}
