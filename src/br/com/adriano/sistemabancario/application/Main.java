package br.com.adriano.sistemabancario.application;

import br.com.adriano.sistemabancario.exception.OperacaoBancariaException;
import br.com.adriano.sistemabancario.model.ContaCorrente;
import br.com.adriano.sistemabancario.model.ContaPoupanca;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        ContaPoupanca contaPoupanca = new ContaPoupanca(4,"kyota",1500, true, 0.015);
        ContaCorrente contaCorrente = new ContaCorrente(3, "Manel",1200,true, 0.01);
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
            System.out.println("8 - Aplicar rendimento");
            System.out.println("0 - sair");
            System.out.println("Escolha uma opção!");
            opcao = lerOpcao(scn);
            switch (opcao) {
                case 1:
                    System.out.println("Digite o valor!");
                    double valorDeposito = lerValor(scn);
                    try {
                        contaPoupanca.depositar(valorDeposito);
                        System.out.println("Depósito realizado com sucesso");
                    } catch (OperacaoBancariaException exception) {
                        System.out.println(exception.getMessage());
                    }

                    break;
                case 2:
                    System.out.println("Digite o valor!");
                    double valorSaque = lerValor(scn);
                    try {
                        contaCorrente.sacar(valorSaque);
                        System.out.println("Saque realizado com sucesso");
                    } catch (OperacaoBancariaException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case 3:
                    System.out.println("Digite o valor!");
                    double valorTransferencia = lerValor(scn);
                    try {
                        contaPoupanca.transferir(contaCorrente, valorTransferencia);
                        System.out.println("Transferência realizada!");
                    } catch (OperacaoBancariaException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case 4:
                    System.out.println("Conta 1: ");
                    System.out.println("Saldo: "+contaPoupanca.consultarSaldo());
                    System.out.println("----------------");
                    System.out.println("Conta 2: ");
                    System.out.println("Saldo: "+contaCorrente.consultarSaldo());

                    break;
                case 5:
                    System.out.println("Extrato conta 1: ");
                    contaPoupanca.exibirExtrato();
                    System.out.println("------------------");
                    System.out.println("Extrato conta 2: ");
                    contaCorrente.exibirExtrato();
                    break;
                case 6:
                    contaPoupanca.ativar();
                    System.out.println("A conta está ativa!");
                    break;
                case 7:
                    contaPoupanca.desativar();
                    System.out.println("A conta está inativa!");
                    break;
                case 8:
                    try {
                        contaPoupanca.aplicarRendimento();
                        System.out.println("O rendimento foi aplicado!");
                    } catch (OperacaoBancariaException exception) {
                        System.out.println(exception.getMessage());
                    }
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
