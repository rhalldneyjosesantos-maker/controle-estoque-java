# Controle de estoque em Java

Sistema simples em Java para controle de estoque, com os dados salvos em arquivo. Projeto de portfólio de operações e logística.

A ideia foi praticar Java com um problema que eu conheço do trabalho: saber o que tem em estoque, o que entrou, o que saiu e o que está acabando.

## O que faz

- Listar produtos
- Cadastrar produto (código, nome, quantidade, preço)
- Entrada e saída de estoque
- Resumo do estoque (total de itens, valor total e alerta de estoque baixo)
- Salva tudo em `estoque.txt` e carrega na próxima execução

## Como rodar

Precisa do Java instalado.

```bash
javac src/Main.java -d out
java -cp out Main
```

## Tecnologias

- Java
- Leitura e escrita de arquivos (`estoque.txt`)
- Collections e Stream API

## O que eu aprendi

Estou aprendendo Java. Neste projeto, pratiquei leitura e escrita de arquivos, listas, Stream API e como organizar um programa pequeno em métodos.

---

Projeto de Rhalldney Santos, estudante de ADS no SENAC Porto Digital.
