# Controle de Estoque em Java

Sistema simples em Java para controle de estoque, com os dados salvos em arquivo — projeto de portfólio de operações/logística.

## O que faz

- Listar produtos
- Cadastrar produto (código, nome, quantidade, preço)
- Entrada e saída de estoque
- Resumo do estoque (total de itens, valor total e alerta de estoque baixo)
- Salva tudo em `estoque.txt` e carrega na próxima execução

## Como rodar

```bash
javac src/Main.java -d out
java -cp out Main
```

## Tecnologias

- Java
- Leitura e escrita de arquivos (`estoque.txt`)
- Collections e Stream API

Projeto de Rhalldney Santos, estudante de ADS no SENAC Porto Digital.
