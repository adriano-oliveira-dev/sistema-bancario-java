package br.com.adriano.sistemabancario.model;

import br.com.adriano.sistemabancario.exception.*;

public class ContaBancaria {
    private int numero;
    private String titular;
    private double saldo;
    private boolean ativa;
    private String[] movimentacoes;
    private int quantidadeMovimentacoes;

    public ContaBancaria(int numero, String titular, double saldo, boolean ativa) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
        this.ativa = ativa;
        this.movimentacoes = new String[10];
    }

    public void depositar(double valor) throws OperacaoBancariaException {
        validarContaAtiva();
        validarValor(valor);
        this.saldo += valor;
        registrarMovimentacao("Depósito no valor de: "+valor);
    }

    public void sacar(double valor) throws OperacaoBancariaException {
        validarContaAtiva();
        validarValor(valor);
        if (valor > this.saldo) {
            throw new SaldoInsuficienteException(valor, this.saldo);
        }
        this.saldo -= valor;
        registrarMovimentacao("Saque no valor de: "+valor);
    }

    public void transferir(ContaBancaria contaDestino, double valor) throws OperacaoBancariaException {
        validarContaAtiva();
        if (contaDestino == null){
            throw new TransferenciaInvalidaException();
        }
        if (contaDestino == this){
            throw new TransferenciaInvalidaException();
        }
        contaDestino.validarContaAtiva();
        validarValor(valor);
        if (valor > this.saldo) {
            throw new SaldoInsuficienteException(valor, this.saldo);
        }
        saldo = saldo - valor;

        contaDestino.saldo = contaDestino.saldo + valor;
        registrarMovimentacao("Transferência enviada para: " + contaDestino.numero + " no valor de: " + valor);
        contaDestino.registrarMovimentacao("Transferência Recebida de: " + this.numero + " no valor de: " + valor);


    }

    public void consultarSaldo() {
        double saldoAtual = this.saldo;
        System.out.println("Seu saldo atual é : " + saldoAtual);
    }

    public void ativar() {
        this.ativa = true;
    }

    public void desativar() {
        this.ativa = false;
    }

    public boolean estaAtiva() {
        return this.ativa;

    }

    private void registrarMovimentacao(String descricao) {
        garantirCapacidadeMovimentacoes();
        movimentacoes[quantidadeMovimentacoes] = descricao;
        quantidadeMovimentacoes++;
    }


    public void exibirExtrato() {
        for (int i = 0; i < quantidadeMovimentacoes; i++) {
            System.out.println(movimentacoes[i]);
        }
    }

    private void validarValor(double valor) throws ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException(valor);
        }
    }

    private void validarContaAtiva() throws ContaInativaException {
        if (!estaAtiva()) {
            throw new ContaInativaException(this.titular, this.numero);
        }
    }

    public void exibirResumo() {

    }
    private void garantirCapacidadeMovimentacoes(){

        if(quantidadeMovimentacoes >= movimentacoes.length){
            String[] movimentacoes2 = new String[movimentacoes.length * 2];
            for (int i = 0; i <movimentacoes.length ; i++) {
               movimentacoes2[i] = movimentacoes[i];
            }
           movimentacoes = movimentacoes2;

        }
    }
}
