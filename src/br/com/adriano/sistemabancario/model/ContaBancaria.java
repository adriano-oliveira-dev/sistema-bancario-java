package br.com.adriano.sistemabancario.model;

import br.com.adriano.sistemabancario.exception.*;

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

    public void depositar(double valor) throws OperacaoBancariaException {
        validarContaAtiva();
        validarValor(valor);
        this.saldo += valor;
    }

    public void sacar(double valor) throws OperacaoBancariaException {
        validarContaAtiva();
        validarValor(valor);
        if (valor > this.saldo) {
            throw new SaldoInsuficienteException(valor, this.saldo);
        }
        this.saldo -= valor;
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

    }

    public void exibirExtrato() {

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
}
