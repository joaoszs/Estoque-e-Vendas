# Sistema de Estoque e Vendas

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![POO](https://img.shields.io/badge/Paradigma-POO-007396?style=flat-square)
![Status](https://img.shields.io/badge/Status-Em%20desenvolvimento-yellow?style=flat-square)

## Sobre o projeto

Sistema de gerenciamento de estoque e vendas desenvolvido em Java, com foco na aplicação prática dos conceitos de Programação Orientada a Objetos (POO), modelagem de domínio e implementação de regras de negócio.

O projeto simula operações de uma loja, permitindo cadastrar produtos, controlar quantidades em estoque, registrar vendas e calcular seus valores.

A proposta é desenvolver uma base sólida em Java, aprimorando a lógica de programação, a organização do código e a aplicação de boas práticas de desenvolvimento de software.

Os dados são mantidos em memória durante a execução, sem necessidade de banco de dados ou frameworks externos.

## Funcionalidades

### Gerenciamento de produtos

- Cadastro de produtos com identificação sequencial.
- Busca de produtos por ID.
- Listagem dos produtos cadastrados.
- Adição e retirada de unidades do estoque.
- Reposição de estoque para produtos já cadastrados.
- Validação dos dados informados no cadastro.
- Controle da disponibilidade de produtos.

### Gerenciamento de vendas

- Criação e busca de vendas por ID.
- Inclusão de produtos e respectivas quantidades em uma venda.
- Registro do preço unitário no momento da criação do item.
- Cálculo de subtotais e do valor total da venda.
- Verificação da disponibilidade em estoque antes da finalização.
- Atualização automática do estoque após a finalização da venda.
- Exibição do resumo da venda.

## Regras de negócio

- O cadastro de produtos exige nome válido, preço positivo e quantidade inicial positiva.
- As movimentações de estoque devem possuir quantidade positiva.
- Não é permitido retirar uma quantidade superior ao estoque disponível.
- Uma venda não pode ser finalizada sem possuir itens.
- Uma venda não pode ser finalizada mais de uma vez.
- Não é permitido adicionar novos itens a uma venda finalizada por meio do método `adicionarItem()`.
- Quando um produto aparece em vários itens de uma mesma venda, suas quantidades são somadas para validar a disponibilidade em estoque.
- Todos os itens são validados antes da baixa no estoque, evitando alterações parciais em caso de estoque insuficiente.
- A data de uma venda não pode ser nula ou futura.

## Tecnologias e conceitos aplicados

| Tecnologia / Conceito | Aplicação |
| --- | --- |
| Java | Linguagem principal do projeto |
| Programação Orientada a Objetos | Modelagem das entidades e seus comportamentos |
| Encapsulamento | Controle de acesso aos atributos das classes |
| Composição e Associação | Relacionamento entre produtos, itens e vendas |
| BigDecimal | Precisão em operações monetárias |
| ArrayList e List | Manipulação de coleções de objetos |
| LocalDate | Manipulação e validação de datas |
| List.copyOf() | Proteção de coleções |
| IllegalArgumentException | Tratamento de argumentos inválidos |
| IllegalStateException | Tratamento de estados inválidos |
| Separação de responsabilidades | Organização das classes em diferentes camadas |

## Estrutura do projeto

```text
Estoque-e-Vendas/
└── src/
    └── main/
        └── br/
            └── estoque/
                ├── app/
                │   └── Main.java
                │
                ├── model/
                │   ├── Produto.java
                │   ├── ItemVenda.java
                │   └── Venda.java
                │
                └── service/
                    └── Loja.java
```

### Responsabilidades das classes

| Classe | Responsabilidade |
| --- | --- |
| Produto | Representa um produto e controla suas movimentações de estoque |
| ItemVenda | Relaciona um produto à quantidade vendida e calcula o subtotal |
| Venda | Gerencia os itens, calcula o valor total e controla a finalização da venda |
| Loja | Centraliza as operações de cadastro, busca, estoque e vendas |
| Main | Ponto de entrada da aplicação e execução dos cenários de teste |

## Diagrama de classes

```mermaid
classDiagram
    Main ..> Loja : utiliza
    Loja "1" --> "0..*" Produto : gerencia
    Loja "1" --> "0..*" Venda : gerencia
    Venda "1" *-- "0..*" ItemVenda : contém
    ItemVenda "0..*" --> "1" Produto : referencia
```

## Fluxo de uma venda

```mermaid
flowchart TD
    A[Cadastrar produto] --> B[Criar venda]
    B --> C[Adicionar itens]
    C --> D[Calcular valor total]
    D --> E[Solicitar finalização]
    E --> F{Estoque suficiente?}
    F -->|Não| G[Lançar exceção]
    F -->|Sim| H[Atualizar estoque]
    H --> I[Finalizar venda]
    I --> J[Exibir resumo]
    G --> K[Preservar estoque original]
```

## Exemplo de funcionamento

Considerando o cadastro de um produto com estoque inicial de 10 unidades e uma venda de 3 unidades:

| Informação | Resultado |
| --- | ---: |
| Produto | Camiseta |
| Preço unitário | R$ 55,49 |
| Estoque inicial | 10 |
| Quantidade vendida | 3 |
| Valor total da venda | R$ 166,47 |
| Estoque após a venda | 7 |

## Como executar o projeto

### Pré-requisitos

- Java JDK 17 ou superior (recomendado).
- Git.
- IDE de sua preferência, como Eclipse ou IntelliJ IDEA.

### 1. Clone o repositório

```bash
git clone https://github.com/joaoszs/Estoque-e-Vendas.git
```

### 2. Acesse o diretório

```bash
cd Estoque-e-Vendas
```

### 3. Execute pela IDE

Importe o projeto em sua IDE, configure o diretório `src` como raiz dos códigos-fonte e execute a classe `Main.java`, localizada no pacote:

```java
main.br.estoque.app
```

### Executando pelo terminal (Linux/macOS)

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -cp out main.br.estoque.app.Main
```

## Testes e validações

O projeto possui cenários de teste implementados na classe `Main`, com o objetivo de verificar o comportamento das classes e garantir o funcionamento das regras de negócio.

- Criação e busca de vendas.
- Inclusão de itens em uma venda.
- Cálculo do valor total.
- Atualização do estoque após a finalização.
- Tentativa de finalização de uma venda sem itens.
- Tentativa de adicionar itens em uma venda finalizada.
- Validação de estoque insuficiente.
- Validação de produtos repetidos em uma mesma venda.
- Preservação do estoque em caso de falha na finalização.
- Cadastro de produtos com valores inválidos.

## Roadmap

- [x] Modelagem das classes de domínio.
- [x] Cadastro e gerenciamento de produtos.
- [x] Controle de estoque.
- [x] Criação e gerenciamento de vendas.
- [x] Implementação de regras de negócio.
- [x] Tratamento de exceções.
- [x] Validação de produtos repetidos em uma venda.
- [x] Validação de estoque antes da finalização.
- [ ] Implementação de menu interativo no terminal.
- [ ] Implementação de testes unitários com JUnit.
- [ ] Aprimoramento das validações e do encapsulamento.
- [ ] Implementação de relatórios de vendas e estoque.
- [ ] Persistência de dados em banco de dados.

## Objetivos de aprendizado

Este projeto foi desenvolvido com o propósito de consolidar conhecimentos fundamentais de desenvolvimento de software utilizando Java, com ênfase em:

- Programação Orientada a Objetos.
- Lógica de programação.
- Modelagem de domínio.
- Organização e legibilidade de código.
- Separação de responsabilidades.
- Implementação de regras de negócio.
- Integridade e consistência dos dados.
- Tratamento de exceções.
- Boas práticas de desenvolvimento.

## Autor

Desenvolvido por **João**.

[![GitHub](https://img.shields.io/badge/GitHub-joaoszs-181717?style=flat-square&logo=github)](https://github.com/joaoszs)

---

Projeto desenvolvido para fins educacionais e evolução contínua no desenvolvimento de software com Java.
