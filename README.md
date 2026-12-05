# DevStore — Sistema de Gestão de Estoque

Projeto pessoal. Autor: João Augusto.

Sistema de console para controle de estoque e vendas de uma loja fictícia, com cadastro de eletrônicos e vestuário, controle de posições em um galpão, ordenação, cálculo de preço final e persistência em arquivo.

## Requisitos

- JDK 8 ou superior (o código não usa recursos de versões mais recentes)

## Como executar

```bash
# compilar (a partir da pasta do projeto)
javac -d out src/*.java

# executar
java -cp out Main
```

Os dados são gravados no arquivo `estoque.txt`, criado na pasta de execução.

## Funcionalidades

| Opção | Função |
|---|---|
| 1 / 2 | Cadastrar eletrônico ou vestuário |
| 3 | Buscar produto por código |
| 4 | Listar produtos |
| 5 / 6 | Alocar produto no galpão e exibir o mapa |
| 7 | Ordenar por preço (Bubble Sort) |
| 8 | Ordenar por nome (Selection Sort) |
| 9 | Exibir preços finais |
| 10 | Vender produto (gera nota fiscal, se o produto for vendável) |
| 11 | Remover produto |
| 0 | Salvar e sair |

## Estrutura

```
src/
├── Produto.java          classe abstrata base
├── Eletronico.java       subclasse com garantia e voltagem; imposto de 15%
├── Vestuario.java        subclasse com tamanho, cor, material e desconto
├── Vendavel.java         interface para produtos com nota fiscal
├── EstoqueException.java exceção de regra de negócio
├── Estoque.java          lista de produtos, busca, venda, remoção e ordenação
├── Arquivo.java          leitura e gravação do arquivo de dados
└── Main.java             menu e interação com o usuário
```

## Limitações conhecidas

- A validação de dados é parcial: o construtor não passa pelos setters, e tamanho e desconto não são verificados.
- Ao remover um produto, a posição dele no galpão não é liberada.
- O galpão não é salvo em arquivo; ao reiniciar, as posições ficam vazias.
- Entradas não numéricas no menu encerram o programa.

Melhorias futuras: validação completa no construtor, tratamento de entrada no menu e persistência do galpão.
