# 📦 Exercícios — Dominando Vetores em Java

Exercícios práticos focados na manipulação de vetores em Java, cobrindo ordenação, transformação de dados e operações com caracteres.

---

## 📁 Estrutura do Projeto

```
src/
└── exercicios/
    ├── Exercicio1.java
    ├── Exercicio2.java
    └── Exercicio3.java
```

---

## 📝 Exercício 1 — Ordenação e Contagem de Vogais

### Descrição
- Recebe um vetor de `n` números inteiros fornecidos pelo usuário
- Ordena o vetor utilizando o algoritmo **Bubble Sort**
- Recebe um nome e exibe a quantidade de vogais que ele possui

### Conceitos praticados
- Vetores de inteiros
- Algoritmo de ordenação Bubble Sort
- Vetor de `char` e manipulação de Strings

### Exemplo
```
Quantos numeros deseja inserir? 4
Digite os 4 numeros:
  Numero 1: 15
  Numero 2: 3
  Numero 3: 9
  Numero 4: 1

Vetor ordenado: 1 3 9 15

Digite um nome: Maria Clara
O nome "Maria Clara" possui 5 vogal(is).
```

---

## 📝 Exercício 2 — Transformação de Vetores

### Descrição
- Recebe um vetor de `n` números inteiros fornecidos pelo usuário
- Percorre o vetor e transforma cada elemento:
    - Se o valor for **par** → multiplica por 2
    - Se o valor for **ímpar** → eleva ao quadrado
- Exibe o vetor transformado

### Conceitos praticados
- Operador módulo `%` para verificar paridade
- `Math.pow()` para potenciação
- Manipulação de vetores in-place

### Exemplo
```
Quantos numeros deseja inserir? 5
Digite os 5 numeros:
  Numero 1: 5
  Numero 2: 11
  Numero 3: 4
  Numero 4: 2
  Numero 5: 1

Novo vetor: [25, 121, 8, 4, 1]
```

---

## 📝 Exercício 3 — Inversão de Nome

### Descrição
- Recebe um nome qualquer do usuário
- Converte o nome em um vetor de `char`
- Inverte o vetor trocando as posições das pontas até o meio
- Exibe o nome invertido

### Conceitos praticados
- Conversão de `String` para `char[]` com `toCharArray()`
- Lógica de inversão com variável auxiliar
- Reconstrução de `String` a partir de vetor de `char`

### Exemplo
```
Digite um nome: EBAC
Nome invertido: CABE
```

---

## 🚀 Como executar

1. Clone ou baixe o projeto
2. Abra na IDE de sua preferência (recomendado: **IntelliJ IDEA**)
3. Navegue até `src/exercicios/`
4. Clique com o botão direito no exercício desejado
5. Selecione **Run 'ExercicioX.main()'**

---

## 🛠️ Tecnologias

- Java 21
- IntelliJ IDEA