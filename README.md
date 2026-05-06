# 📦 Java — Polimorfismo e Herança com Produtos

Repositório criado para documentar um exercício desenvolvido de forma independente, praticando **Polimorfismo** e **Herança** em Java, com base nos ensinamentos do curso do professor Nélio Alves (Udemy).

---

## 📁 Estrutura do Projeto

```text
HerancaEPolimorfismo/
└── src/
    ├── entities/
    │   ├── Product.java
    │   ├── ImportedProduct.java
    │   └── UsedProduct.java
    └── Main.java
```

O arquivo `Main.java` é responsável pela leitura dos dados e exibição das price tags. Dentro do pacote `entities`, temos `Product.java` que é a classe mãe representando um produto base, `ImportedProduct.java` que é a subclasse representando um produto importado com taxa alfandegária e `UsedProduct.java` que é a subclasse representando um produto usado com data de fabricação.

---

## 📚 O que aprendi

### 🔹 Polimorfismo (`@Override`)

Polimorfismo é o mecanismo que permite que um mesmo método se comporte de formas diferentes dependendo do objeto real em uso. No projeto, as três classes (`Product`, `ImportedProduct` e `UsedProduct`) possuem o método `priceTag()`, mas cada uma o implementa de forma diferente — a classe mãe exibe apenas o nome e o preço, a importada adiciona a taxa alfandegária, e a usada exibe a data de fabricação.

### 🔹 Herança (`extends`)

Herança permite que as classes filhas reutilizem os atributos `name` e `price` e o método `priceTag()` já definidos em `Product`, sem precisar redeclará-los. Tanto `ImportedProduct` quanto `UsedProduct` herdam de `Product` com a palavra-chave `extends`.

### 🔹 Palavra-chave `super`

A palavra `super` foi usada nos construtores das classes filhas para reaproveitar a inicialização de `name` e `price` já definida em `Product`, antes de definir os seus próprios atributos específicos (`customsFee` e `manufactureDate`).

### 🔹 Modificador `protected`

Os atributos `name` e `price` foram declarados como `protected` em `Product` para que as subclasses pudessem acessá-los diretamente dentro dos seus próprios métodos `priceTag()`, sem precisar chamar os getters.

### 🔹 Sobrescrita de métodos (`@Override`)

A anotação `@Override` foi usada em `ImportedProduct` e `UsedProduct` para indicar explicitamente que estão redefinindo o comportamento do método `priceTag()` da classe mãe. Isso permite que o Java detecte erros em tempo de compilação caso o método não exista na superclasse.

### 🔹 Leitura de dados com `Scanner`

O `Scanner` foi utilizado no `Main.java` para ler do teclado o tipo do produto (`c`, `u` ou `i`), o nome, o preço e os dados específicos de cada tipo, instanciando o objeto correto com base na escolha do usuário.

### 🔹 `LocalDate` e `DateTimeFormatter`

A data de fabricação do `UsedProduct` é lida como `String` e convertida para `LocalDate` usando `DateTimeFormatter` com o padrão `dd/MM/yyyy`. Isso é necessário para manipular datas de forma moderna em Java, evitando o uso da classe legada `java.util.Date`.

---

## 🧠 Conceito Principal

Todo `ImportedProduct` **é um** `Product`, e todo `UsedProduct` **é um** `Product`. Essa relação de **"é um"** é o que define quando usar herança — e o polimorfismo garante que cada um responda ao `priceTag()` do seu próprio jeito.

---

## 🛠️ Tecnologias Utilizadas

Java 25 · IntelliJ IDEA · Git e GitHub

---

## 👨‍💻 Autor

**André Cano** — Estudante de Engenharia de Software na FIAP, aprendendo Java com o curso do professor Nélio Alves na Udemy.
