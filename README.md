# Sistema Bancário em Java

Aplicação de console desenvolvida como prática dos conteúdos estudados até a aula 105 da Maratona Java do DevDojo.

O projeto simula operações bancárias básicas e foi construído de forma incremental, com foco em orientação a objetos, encapsulamento, herança, sobrescrita, regras de negócio e exceções checked personalizadas.

## Funcionalidades implementadas

- Criação de contas bancárias com número, titular, saldo inicial e estado ativo/inativo
- Depósito e saque
- Consulta de saldo
- Ativação e desativação de contas
- Bloqueio de movimentações em contas inativas
- Transferência entre contas
- Validação de valores iguais ou menores que zero
- Validação de saldo insuficiente
- Validação da conta de destino em transferências
- Extrato de depósitos, saques e transferências
- Armazenamento das movimentações em array com expansão automática de capacidade
- Menu de console com `Scanner`, `do/while` e `switch`
- Depósito, saque, transferência, consulta, extrato e controle de ativação integrados ao menu
- Validação de entradas numéricas do menu
- `ContaBancaria` como classe abstrata
- `ContaCorrente` com taxa percentual de saque
- `ContaPoupanca` com aplicação de rendimento

## Regras de negócio

- Depósitos, saques e transferências aceitam apenas valores maiores que zero.
- Uma conta inativa não pode realizar movimentações.
- Saques e transferências não podem ultrapassar o saldo disponível.
- Uma transferência exige uma conta de destino válida e ativa.
- Não é permitido transferir para a própria conta.
- Uma transferência concluída registra uma saída na origem e uma entrada no destino.
- Operações rejeitadas não alteram o saldo nem são registradas no extrato.
- O saque da conta-corrente debita o valor solicitado acrescido de sua taxa percentual.
- O rendimento da poupança é calculado sobre o saldo atual e creditado na própria conta.

## Tipos de conta

```text
ContaBancaria (abstrata)
├── ContaCorrente
└── ContaPoupanca
```

### Conta-corrente

Sobrescreve o método `sacar()` com `@Override`. O valor total debitado corresponde ao saque solicitado acrescido da taxa configurada, enquanto as validações e a movimentação são reaproveitadas por meio de `super.sacar(...)`.

### Conta-poupança

Possui uma taxa de rendimento própria e o método `aplicarRendimento()`. O rendimento é calculado sobre o saldo atual e creditado utilizando o comportamento de depósito herdado.

## Exceções personalizadas

Todas as exceções do domínio são checked e herdam de `OperacaoBancariaException`:

```text
OperacaoBancariaException
├── ContaInativaException
├── SaldoInsuficienteException
├── TransferenciaInvalidaException
└── ValorInvalidoException
```

## Estrutura do projeto

```text
src/
└── br/com/adriano/sistemabancario/
    ├── application/
    │   └── Main.java
    ├── exception/
    │   ├── ContaInativaException.java
    │   ├── OperacaoBancariaException.java
    │   ├── SaldoInsuficienteException.java
    │   ├── TransferenciaInvalidaException.java
    │   └── ValorInvalidoException.java
    └── model/
        ├── ContaBancaria.java
        ├── ContaCorrente.java
        └── ContaPoupanca.java
```

## Conceitos praticados

- Classes, objetos e construtores
- Encapsulamento
- Métodos e regras de negócio
- Arrays e expansão manual de capacidade
- Herança aplicada à hierarquia de exceções
- Classe abstrata
- Herança entre classes do domínio
- Sobrescrita com `@Override`
- Reaproveitamento de comportamento com `super`
- Especialização de subclasses
- Exceções checked personalizadas
- `throw`, `throws`, `try` e `catch`
- Comparação de referências com `this`
- Entrada de dados com `Scanner`
- Estruturas `switch` e `do/while`
- Git e commits incrementais

## Como executar

1. Clone o repositório:

   ```bash
   git clone https://github.com/adriano-oliveira-dev/sistema-bancario-java.git
   ```

2. Abra o projeto no IntelliJ IDEA.
3. Execute a classe `Main`, localizada no pacote `br.com.adriano.sistemabancario.application`.
4. Use as opções apresentadas no console.

> Nesta versão, a conta 1 é uma conta-poupança e a conta 2 é uma conta-corrente. Depósitos, ativação, desativação e rendimento são aplicados à poupança; saques são realizados na corrente; e transferências seguem da poupança para a corrente.

## Evolução do projeto

- [x] Conta bancária, depósito e saque
- [x] Exceções checked personalizadas
- [x] Ativação, desativação e validação de conta ativa
- [x] Transferência entre contas
- [x] Extrato de movimentações usando array
- [x] Expansão automática do array de movimentações
- [x] Integrar as operações ao menu de console
- [x] Tratar entradas inválidas no menu
- [x] Implementar `ContaCorrente` e `ContaPoupanca`
- [x] Praticar classe abstrata, herança, sobrescrita e `super`
- [x] Adicionar taxa de saque à conta-corrente
- [x] Adicionar rendimento à conta-poupança
- [ ] Adicionar testes unitários quando esse conteúdo for estudado
- [ ] Avaliar o uso de `BigDecimal` em uma evolução futura

## Objetivo de aprendizagem

O projeto é desenvolvido uma funcionalidade por vez. Cada etapa é implementada, testada manualmente, revisada e registrada em um commit descritivo antes do próximo avanço.
