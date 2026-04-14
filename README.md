
# Corretora-RMI

Este projeto tem como objetivo desenvolver um sistema de corretora de ações, criado com **Java RMI**, a fim de colocar em prática conceitos aprendidos na disciplina de Sistemas Distribuídos, implementando comunicação cliente-servidor com suporte a **callbacks em tempo real**. Abaixo, é apresentado sua estrutura e composição, junto a sua forma de operação.


## Descrição

O sistema simula uma corretora de ações onde um servidor centraliza o gerenciamento das ações (BTC, ETH, SOL, IBOV,etc.) onde múltiplos clientes se conectam remotamente para consultar e atualizar preços. Quando o preço de uma ação é atualizado, todos os clientes conectados recebem uma **notificação automática** via callback RMI.


## Estrutura dos Arquivos

Entre as diversas classes do projeto, temos: **Servidor.java** (servidor RMI com interface de linha de comando para gerenciar as ações); **Cliente.java** (cliente RMI com reconexão automática e recebimento de notificações); **EditRemote.java** (interface remota que define as operações disponíveis no servidor); **ClienteRemote.java** (interface remota do cliente para receber callbacks); **EditImpl.java** (implementação da interface `EditRemote`); **Acao.java** (modelagem de dados representando uma ação (nome e preco)); **Alertas.java** (gerencia a lista de clientes e dispara notificações de broadcast).


## Execução

### 1. Compilar

```bash
javac *.java
```

### 2. Iniciar o Servidor

```bash
java Servidor
```
O servidor vai iniciar na porta `2323` com as ações BTC, ETH, SOL e IBOV já cadastradas.


### 3. Iniciar o Cliente

```bash
java Cliente
```


## Comandos e Funcionalidades

### Servidor e Cliente

Entre os comandos, temos **help** que exibe a lista de comandos, **list** que vai listar todas as ações cadastradas, **update** que atualiza o preço de uma ação, **value** que e xibe o preço de uma ação escolhida, **add (apenas em servidor)** que cadastra uma nova ação, e **close** que encerra a conexão e fecha o servidor.
Neste projeto temos as funcionalidades de **comunicação remota** via Java RMI, **callbacks em tempo real** onde os clientes são notificados ao atualizar ou adicionar ações, **reconexão automática** em que o cliente tenta se reconectar automaticamente em caso de falha, e **remoção de clientes desconectados** onde clientes desconectados são removidos da lista automaticamente. 
Para executar este projeto, você vai precisar do Java 8 (ou superior) instalado.
