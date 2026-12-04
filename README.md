# 📦 Sistema de Gestão Logística — TechStore (Aula 12 / UC12)

Repositório contendo as atividades práticas e desafios desenvolvidos em **Java** para a **Aula 12 (UC12 - 2026)**, com foco em modularização com métodos estáticos (`static`), manipulação de vetores (arrays unidimensionais) e matrizes bidimensionais aplicadas ao controle de estoque e mapeamento de depósitos da **TechStore Soluções Tecnológicas**.

---

## 📂 Estrutura do Projeto

```text
Aula12_TechStore_Java/
├── Atividade01_BibliotecaMetodos.java       # Biblioteca de métodos estáticos de exibição institucional
├── Atividade02_ProdutosPromocao.java        # Filtragem de produtos em promoção com estoque disponível (arrays)
├── Atividade03_MapeamentoDeposito.java      # Representação visual de depósito 3x3 (matrizes)
├── DesafioIntermediario_Mapa4x4.java        # Expansão do mapeamento para Centro de Distribuição 4x4
├── DesafioAvancado_PainelGerencial.java     # Painel gerencial com contagem e cálculo percentual de ocupação
├── .gitignore                               # Arquivos compilados e de IDE ignorados no versionamento
└── README.md                                # Documentação do projeto
```

---

## 🚀 Descrição das Atividades e Desafios

1. **`Atividade01_BibliotecaMetodos.java`**
   - Implementa métodos estáticos (`exibirBoasVindas`, `exibirNomeEmpresa`, `exibirVersaoSistema`) para padronizar cabeçalhos e informações institucionais do sistema.
2. **`Atividade02_ProdutosPromocao.java`**
   - Percorre vetores paralelos (`produtos[]` e `estoque[]`) e exibe apenas os itens promocionais com saldo maior que zero (`estoque[i] > 0`).
3. **`Atividade03_MapeamentoDeposito.java`**
   - Utiliza uma matriz `3x3` (`String[][]`) para mapear corredores e posições do depósito, identificando espaços **Livres (`[L]`)** e **Ocupados (`[O]`)**.
4. **`DesafioIntermediario_Mapa4x4.java`**
   - Escala a estrutura de mapeamento para uma matriz `4x4` representando o Centro de Distribuição TechStore.
5. **`DesafioAvancado_PainelGerencial.java`**
   - Adiciona inteligência gerencial ao mapa `4x4` por meio dos métodos `contarLivres()`, `contarOcupadas()` e `exibirResumo()`, calculando o total de posições e o percentual de ocupação (`62,5%` no cenário base).

---

## 🛠️ Pré-requisitos e Como Executar

### Pré-requisitos
- **Java JDK 17+** (ou qualquer versão compatível com Java 8+) instalado e configurado no `PATH`.

### Compilação e Execução via Terminal

1. Acesse a pasta do projeto:
   ```bash
   cd Aula12_TechStore_Java
   ```

2. Compile todos os arquivos `.java`:
   ```bash
   javac *.java
   ```

3. Execute a classe desejada:
   ```bash
   java Atividade01_BibliotecaMetodos
   java Atividade02_ProdutosPromocao
   java Atividade03_MapeamentoDeposito
   java DesafioIntermediario_Mapa4x4
   java DesafioAvancado_PainelGerencial
   ```

---

## 📌 Conceitos Aplicados
- Declaração e invocação de métodos estáticos (`public static void` e com retorno `int`)
- Estruturas de repetição (`for` simples e aninhado)
- Estruturas de decisão (`if`) e comparação de strings (`equalsIgnoreCase`)
- Manipulação de arrays unidimensionais e matrizes bidimensionais (`String[][]`)
- Formatação de saída no console (`System.out.printf`)
