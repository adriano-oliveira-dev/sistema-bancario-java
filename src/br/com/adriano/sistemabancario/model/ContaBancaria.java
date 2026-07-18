package br.com.adriano.sistemabancario.model;

import br.com.adriano.sistemabancario.exception.OperacaoBancariaException;
import br.com.adriano.sistemabancario.exception.SaldoInsuficienteException;
import br.com.adriano.sistemabancario.exception.ValorInvalidoException;

public class ContaBancaria {
    private int numero;
    private String titular;
    private double saldo;
    private boolean ativa;
    private String[] movimentacoes;

    public ContaBancaria(int numero, String titular, double saldo, boolean ativa) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
        this.ativa = ativa;
    }

    public void depositar(double valor) throws ValorInvalidoException {
        validarValor(valor);
        this.saldo += valor;
        System.out.println("Operação realizada com sucesso!");
    }

    public void sacar(double valor) throws OperacaoBancariaException {
        validarValor(valor);
        if (valor > this.saldo) {
            throw new SaldoInsuficienteException(valor, this.saldo);
        }
        this.saldo -= valor;
    }

    public void transferir(String destino, double valor) {

    }

    public void consultarSaldo() {
        double saldoAtual = this.saldo;
        System.out.println("Seu saldo atual é : " + saldoAtual);
    }

    public void ativar() {

    }

    public void desativar() {

    }

    private void estaAtiva(){

    }
    private void registrarMovimentacao(String descricao){

    }
    public void exibirExtrato(){

    }
    private void validarValor(double valor) throws ValorInvalidoException {
        if(valor<=0){
            throw new ValorInvalidoException(valor);
        }
    }
    private void validarContaAtiva(){

    }
    public void exibirResumo(){

    }
}
