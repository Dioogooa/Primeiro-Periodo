# Primeiro Período — Análise e Desenvolvimento de Sistemas

Repositório de estudos, exercícios e projetos desenvolvidos durante o **1º período de Análise e Desenvolvimento de Sistemas (ADS)**. Este espaço registra minha evolução inicial na programação, com foco principalmente em lógica de programação e fundamentos da linguagem **Java**.

A proposta é manter um histórico prático do aprendizado: desde os primeiros algoritmos e estruturas de decisão até exercícios com vetores, processamento de dados e pequenos sistemas em console.

---

## Objetivos do repositório

- Registrar os conteúdos estudados durante o primeiro período.
- Praticar lógica de programação por meio de exercícios.
- Desenvolver o raciocínio para resolver problemas utilizando Java.
- Armazenar projetos e atividades acadêmicas.
- Manter uma referência para revisitar conceitos e acompanhar minha evolução.

## Tecnologias e ferramentas

| Tecnologia / ferramenta | Utilização |
|---|---|
| **Java** | Linguagem utilizada na maior parte dos exercícios e projetos. |
| **JDK** | Compilação e execução dos programas Java. |
| **IntelliJ IDEA** | Ambiente de desenvolvimento identificado em parte dos projetos. |
| **Scanner** | Leitura de dados informados pelo usuário no console. |
| **Arquivos TXT** | Persistência simples de dados, cotações e histórico de operações. |

---

# Conteúdos estudados

## 1. Fundamentos de algoritmos e lógica de programação

O início dos estudos foi voltado à construção do raciocínio lógico necessário para transformar problemas em sequências de instruções que o computador consiga executar.

- Sequência lógica de instruções.
- Entrada, processamento e saída de dados.
- Declaração e inicialização de variáveis.
- Tipos primitivos e manipulação de valores.
- Operadores aritméticos.
- Operadores relacionais e lógicos.
- Expressões e precedência de operadores.
- Conversão de tipos (*casting*).
- Uso de métodos básicos da linguagem.
- Exibição de informações no console com `System.out.print`, `println` e `printf`.

## 2. Entrada e saída de dados

A interação com o usuário foi praticada principalmente por meio da classe `Scanner`.

- Leitura de números inteiros e decimais.
- Leitura de textos e caracteres.
- Captura de opções de menus.
- Conversão e validação das informações recebidas.
- Formatação de resultados no terminal.
- Cuidados com a leitura de texto após valores numéricos, utilizando `nextLine()` para consumir a quebra de linha pendente.

## 3. Estruturas condicionais

As estruturas de decisão foram utilizadas para controlar o fluxo dos programas de acordo com condições e regras de negócio.

**Conteúdos praticados:**

- `if` e `else`.
- Condições encadeadas com `else if`.
- Condições compostas.
- Operadores `&&` (E), `||` (OU) e `!` (negação).
- Comparações entre valores.
- Validação de entradas e tratamento de opções inválidas.
- Decisões com múltiplos cenários.

**Exercícios e aplicações identificados:**

- Comparação e identificação do maior entre números.
- Classificação de triângulos em equilátero, isósceles e escaleno.
- Verificação de números palíndromos.
- Identificação de quadrados perfeitos.
- Cálculo de funções por partes.
- Cálculo de tarifas, descontos e acréscimos.
- Classificação eleitoral e análise de faixas etárias.
- Cálculo de equações do segundo grau (fórmula de Bhaskara).
- Pequenos jogos de adivinhação e validação de regras.

## 4. Estruturas de seleção — switch/case

Também foram desenvolvidos programas utilizando `switch` para organizar decisões baseadas em opções numéricas ou categorias.

- Estrutura `switch`, blocos `case`, uso de `break` e opção `default`.
- Criação de menus interativos.
- Encaminhamento da execução para diferentes operações.

Um exemplo é a calculadora em console, com opções para soma, subtração, multiplicação e divisão. Também há menus que permitem selecionar e executar diferentes exercícios.

## 5. Estruturas de repetição

As estruturas de repetição foram utilizadas para executar operações várias vezes, percorrer sequências e processar conjuntos de dados.

**Estruturas estudadas:**

- `while`: repetição controlada por condição.
- `do while`: execução inicial garantida, com verificação posterior.
- `for`: repetição com controle de inicialização, condição e incremento.
- Contadores e acumuladores.
- Condições de parada.
- Laços aninhados.
- Validação de dados durante a repetição.

**Problemas praticados:**

- Tabuada de um número.
- Contagem crescente e decrescente.
- Cálculo de médias de notas e idades.
- Contagem de pessoas por faixa etária.
- Levantamento de informações sobre grupos de pessoas.
- Cálculo de quantidade de aprovados e reprovados.
- Processamento de cadastros até que uma condição de encerramento seja informada.
- Cálculos estatísticos com contadores e somatórios.

## 6. Vetores e manipulação de coleções

Uma parte importante do repositório é dedicada aos vetores (*arrays*), utilizados para armazenar e processar vários valores em uma única estrutura.

**Conceitos praticados:**

- Declaração e inicialização de vetores.
- Definição de tamanho.
- Acesso aos elementos por índice.
- Percorrimento com estruturas de repetição.
- Leitura e armazenamento de dados.
- Pesquisa de valores.
- Alteração e reorganização de elementos.
- Vetores paralelos para relacionar informações, como nome, idade e peso.
- Uso de `length` para obter o tamanho do vetor.

**Problemas desenvolvidos:**

- Exibir uma sequência na ordem inversa.
- Calcular a participação percentual de cada elemento em relação ao total.
- Encontrar a posição de um número dentro de um vetor.
- Gerar e armazenar números primos.
- Somar elementos de dois vetores.
- Comparar vetores e identificar valores em comum.
- Ordenar pontuações em ordem decrescente.
- Calcular lucro total e média mensal a partir de registros diários.
- Calcular IMC utilizando vetores de peso, altura e resultado.
- Classificar números pares e ímpares.
- Armazenar nomes e idades para realizar classificações.
- Contabilizar frequências de respostas e exibir um histograma.

## 7. Validação e consistência de dados

A validação aparece de forma recorrente nos exercícios, especialmente nos programas que recebem dados de usuários.

- Impedir valores negativos em campos que precisam ser positivos.
- Validar intervalos permitidos.
- Verificar opções de menus.
- Solicitar novamente uma informação inválida.
- Validar respostas e caracteres permitidos.
- Evitar processamentos quando não existem registros.
- Utilizar condições de encerramento para controlar a entrada de dados.

## 8. Métodos e organização do programa

Nos projetos mais elaborados, o código foi dividido em métodos para separar responsabilidades e facilitar a leitura.

- Declaração e chamada de métodos.
- Parâmetros e argumentos.
- Retorno de valores.
- Separação de operações em funcionalidades menores.
- Reutilização de trechos de lógica.
- Organização de programas com menus e diferentes operações.

## 9. Manipulação de arquivos

O projeto de câmbio demonstra uma evolução para além da entrada e saída temporária pelo console, utilizando arquivos de texto para armazenar informações.

- Leitura de arquivos com `File` e `Scanner`.
- Escrita e formatação de dados com `Formatter`.
- Utilização de `FileOutputStream` para acrescentar registros.
- Leitura sequencial de registros.
- Busca de informações em arquivos.
- Tratamento de exceções relacionadas a arquivos.
- Fechamento de recursos após a utilização.
- Persistência simples de histórico entre execuções.

## 10. Tratamento de exceções e execução de processos

Nos códigos mais avançados, também aparecem recursos para lidar com situações excepcionais e interagir com o ambiente de execução.

- Uso de `try` e `catch`.
- Tratamento de `FileNotFoundException`.
- Tratamento de `IOException`.
- Tratamento de `NoSuchElementException`.
- Uso de `throws` em métodos.
- Criação de processos com `ProcessBuilder`.
- Execução de comandos no terminal, como a limpeza de tela no Windows.

---

# Projetos e aplicações práticas

Além de exercícios isolados, o repositório possui pequenos programas que combinam diferentes conceitos estudados.

## 1. Calculadora em console

Aplicação de terminal com menu de operações matemáticas.

**Funcionalidades:**
- Soma, subtração, multiplicação e divisão.
- Seleção de operação por menu.
- Exibição do resultado.

**Conceitos aplicados:** entrada de dados, operadores aritméticos, condicionais e `switch/case`.

## 2. Aventura no Reino de Elysium — RPG textual

Pequeno desafio em formato de RPG, executado no console. O programa recebe características do inimigo, permite selecionar uma arma e escolher uma ação para a batalha.

**Elementos implementados:**
- Definição da vida do inimigo.
- Classificação de monstros de acordo com a vida.
- Escolha de arma.
- Escolha entre atacar, defender ou fugir.
- Regras condicionais para determinar os resultados da batalha.

**Conceitos aplicados:** variáveis, entrada de dados, condicionais compostas e controle de fluxo.

## 3. Vision-Câmbio — sistema de câmbio em console

Projeto mais completo do repositório, que simula operações de consulta e aquisição de moedas utilizando cotações armazenadas em arquivos de texto.

**Funcionalidades identificadas:**
- Menu principal.
- Exibição de cotações.
- Busca de moeda pelo código.
- Cálculo do valor convertido para reais.
- Confirmação ou cancelamento de compra.
- Registro de operações no histórico.
- Consulta ao histórico de compras.
- Leitura e escrita em arquivos `cotacoes.txt` e `historico.txt`.

**Conceitos aplicados:** métodos, menus, `switch/case`, estruturas de repetição, validação de dados, arquivos, exceções e organização do código.

> **Observação:** trata-se de um projeto acadêmico com cotações armazenadas localmente, não de uma integração com uma cotação financeira em tempo real.

---

# Organização do repositório

A estrutura atual reúne exercícios em diferentes etapas do aprendizado. Os diretórios e arquivos refletem a organização utilizada durante as aulas e práticas.

| Diretório | Conteúdo |
|---|---|
| `antigos/` | Exercícios e versões anteriores, incluindo listas de condicionais, seleção e desafios. |
| `java/` | Primeiros códigos e exemplos desenvolvidos durante as aulas. |
| `repeticao/` | Exercícios voltados às estruturas de repetição. |
| `lista3/` | Atividades de lógica com processamento e análise de dados. |
| `Vetor/` | Exercícios de arrays, percorrimento, busca, ordenação e cálculos. |
| `banco/` | Projeto Vision-Câmbio e arquivos de dados utilizados pela aplicação. |

A organização pode conter versões antigas, arquivos de apoio e exercícios em diferentes estágios. Nem todos os arquivos representam uma versão final ou revisada.

---

# Aprendizados consolidados

Ao longo do primeiro período, a prática registrada neste repositório contribuiu para desenvolver:

- Raciocínio lógico e decomposição de problemas.
- Capacidade de transformar regras em algoritmos.
- Domínio inicial da sintaxe Java.
- Uso de condicionais e estruturas de repetição.
- Manipulação de vetores e processamento de conjuntos de dados.
- Construção de menus e aplicações de console.
- Validação de entradas e tratamento de situações inesperadas.
- Organização de código por métodos.
- Noções iniciais de persistência por arquivos.
- Desenvolvimento de pequenos sistemas que reúnem vários conceitos.

## Próximos passos

Este repositório representa a base da minha trajetória acadêmica em desenvolvimento de software. A partir desses fundamentos, os próximos estudos avançam para conceitos de programação mais estruturados, orientação a objetos, desenvolvimento de aplicações e outras tecnologias.

---

**Autor:** [Diogo Oliveira](https://github.com/Dioogooa)  
**Curso:** Análise e Desenvolvimento de Sistemas — PUC Goiás  
**Período:** 1º período  
**Linguagem predominante:** Java

---

_Este README documenta os conteúdos identificados nos códigos e projetos presentes no repositório. A descrição não implica que todos os tópicos tenham sido estudados com a mesma profundidade ou que todos os exercícios estejam finalizados._
