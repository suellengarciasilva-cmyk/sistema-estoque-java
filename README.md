# Sistema de Estoque em Java

![Java](https://img.shields.io/badge/Java-17-orange)
![Status](https://img.shields.io/badge/status-conclu%C3%ADdo-brightgreen)

Sistema simples de controle de estoque via terminal, feito em Java puro (sem frameworks), como projeto de estudo de lógica de programação e orientação a objetos.

## Funcionalidades

- **Cadastrar produto**: adiciona um novo produto (código, nome, preço e quantidade) ao estoque.
- **Listar produtos**: exibe todos os produtos cadastrados.
- **Buscar produto**: procura um produto pelo código.
- **Remover produto**: remove um produto pelo código.
- **Atualizar estoque**: edita nome, preço e quantidade de um produto existente.

## Como executar

Pré-requisitos: JDK instalado (Java 8 ou superior).

    javac Estoque.java
    java Estoque

O programa exibe um menu no terminal — digite o número da opção desejada e siga as instruções na tela.

## Estrutura do código

- `Estoque.java` — classe principal com o menu e toda a lógica do sistema (`main`).
- `Produto` — classe que representa um produto, com seus atributos (`codigo`, `nome`, `preco`, `quantidade`) e o método `mostrarProduto()` para exibi-lo.

Os produtos ficam armazenados em uma `ArrayList<Produto>` durante a execução do programa (os dados não são salvos em arquivo ou banco de dados — ao fechar o programa, o estoque é perdido).

## Conceitos praticados

- Estruturas de repetição (`while`, `for`)
- Estruturas condicionais (`if` / `else if`)
- Coleções (`ArrayList`)
- Classes e objetos
- Leitura de entrada do usuário com `Scanner`
- Tratamento de locale e conversão de texto para número (aceita vírgula e ponto no preço)

## Possíveis melhorias futuras

- Persistir os dados em arquivo ou banco de dados (SQLite, por exemplo)
- Encapsular os atributos da classe `Produto` (`private` + getters/setters)
- Validação de entradas inválidas (ex: letras em campos numéricos)

## Autor

Feito por Suellen Garcia (https://github.com/suellengarciasilva-cmyk)
