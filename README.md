# 🗳️ Contador de Votos - Java Collections

Este projeto é um sistema de apuração de votos desenvolvido em Java para consolidar registros provenientes de arquivos externos (`.csv`). O foco principal é demonstrar o uso eficiente do **Java Collections Framework**, especificamente a interface `Map`.

## 📌 Sobre o Projeto
O programa lê um arquivo onde cada linha contém o nome de um candidato e a quantidade de votos obtida em uma determinada urna. O desafio técnico consiste em somar os votos de candidatos que aparecem múltiplas vezes no arquivo, gerando um relatório final consolidado.

## 🛠️ Tecnologias e Conceitos
*   **Linguagem:** Java 17+
*   **Estrutura de Dados:** `LinkedHashMap` (garante a ordem de inserção e busca $O(1)$).
*   **Manipulação de Arquivos:** `BufferedReader` e `FileReader` com `try-with-resources`.
*   **Tratamento de Exceções:** Captura de erros de I/O e formatação de números.

## 📋 Como Funciona
O coração do programa é a lógica de consolidação no `Map`:
1. O sistema verifica se o **Candidato (Chave)** já existe no mapa.
2. Se existir, ele recupera o valor atual, soma com o novo e atualiza a entrada.
3. Se não existir, ele cria uma nova entrada com o valor inicial.

### Exemplo de Entrada (`dados.csv`)
```csv
Alex,10
Bob,15
Alex,5
