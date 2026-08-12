# Sistema Bancário em Java

Aplicação de console desenvolvida como prática dos conteúdos estudados até a aula 105 da Maratona Java do DevDojo.

O projeto simula operações bancárias básicas e está sendo construído de forma incremental, com foco em orientação a objetos, encapsulamento, regras de negócio e exceções checked personalizadas.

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

## Regras de negócio

- Depósitos, saques e transferências aceitam apenas valores maiores que zero.
- Uma conta inativa não pode realizar movimentações.
- Saques e transferências não podem ultrapassar o saldo disponível.
- Uma transferência exige uma conta de destino válida e ativa.
- Não é permitido transferir para a própria conta.
- Uma transferência concluída registra uma saída na origem e uma entrada no destino.
- Operações rejeitadas não alteram o saldo nem são registradas no extrato.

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
        └── ContaBancaria.java
```

## Conceitos praticados

- Classes, objetos e construtores
- Encapsulamento
- Métodos e regras de negócio
- Arrays e expansão manual de capacidade
- Herança aplicada à hierarquia de exceções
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

> O menu já permite executar as principais operações do projeto. Nesta versão, depósito, saque e ativação são realizados na conta 1, e as transferências seguem da conta 1 para a conta 2.

## Evolução do projeto

- [x] Conta bancária, depósito e saque
- [x] Exceções checked personalizadas
- [x] Ativação, desativação e validação de conta ativa
- [x] Transferência entre contas
- [x] Extrato de movimentações usando array
- [x] Expansão automática do array de movimentações
- [x] Integrar as operações ao menu de console
- [ ] Tratar entradas inválidas no menu
- [ ] Implementar `ContaCorrente` e `ContaPoupanca` para praticar herança e sobrescrita
- [ ] Adicionar testes unitários quando esse conteúdo for estudado

## Objetivo de aprendizagem

O projeto é desenvolvido uma funcionalidade por vez. Cada etapa é implementada, testada manualmente, revisada e registrada em um commit descritivo antes do próximo avanço.
