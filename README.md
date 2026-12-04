# Estudos e Exercícios Práticos em Java — Programação Orientada a Objetos (POO)

Repositório dedicado aos estudos, listas de exercícios e atividades práticas desenvolvidas em **Java** durante a graduação em **Licenciatura em Computação (IFTM)**, com foco nos fundamentos de lógica orientada a objetos, encapsulamento, classes, métodos e modelagem matemática.

---

## Organização do Repositório

Todos os códigos-fonte (`.java`) estão descompactados e organizados em pastas navegáveis diretamente pelo GitHub:

```text
Java/
├── ExemploEncapsulamento1/     # Prática de encapsulamento (classes Pessoa e Formacao)
├── ProgOrientadoObjetos/       # Introdução à separação de classes e operações (Soma/Subtração)
├── atividade/                  # Exercícios de geometria analítica e validação em POO
│   ├── Quadrantes1/
│   ├── Quadrante2/
│   └── Quadrante3/
└── Lista-POO/                  # 21 projetos práticos de Programação Orientada a Objetos
    ├── Lista1/  a  Lista21/
```

---

## Índice da Lista de Exercícios (`Lista-POO/`)

| Pasta | Classe Principal de Domínio | Tema Praticado |
| :--- | :--- | :--- |
| `Lista1` | `Numeros.java` | Manipulação e operações com números |
| `Lista2` | `Peso.java` | Cálculos relacionados a peso e conversões |
| `Lista3` | `Equa.java` | Resolução de equações matemáticas |
| `Lista4` | `CustoFinal.java` | Cálculo de custo final e regras percentuais |
| `Lista5` | `IMC.java` | Cálculo e classificação de Índice de Massa Corporal |
| `Lista6` | `Media.java` | Cálculo de médias escolares e aprovação |
| `Lista7` | `Triangulo.java` | Validação e classificação geométrica de triângulos |
| `Lista8` | `Soma.java` | Somatórios com encapsulamento |
| `Lista9` | `Fatorial.java` | Cálculo iterativo de fatorial |
| `Lista10` | `Pessoa.java` | Modelagem de entidade `Pessoa` com atributos e métodos |
| `Lista11` | `ParImpar.java` / `PositivoNegativo.java` | Classificação de paridade e sinal numérico |
| `Lista12` | `Potencia.java` | Cálculo de potenciação |
| `Lista13` | `NumeroPrimo.java` | Verificação de primalidade |
| `Lista14` | `MMC.java` | Cálculo de Mínimo Múltiplo Comum |
| `Lista15` | `MDC.java` | Cálculo de Máximo Divisor Comum |
| `Lista16` | `Fibonacci.java` | Geração da sequência de Fibonacci |
| `Lista17` | `Monitoramento.java` | Registro e acompanhamento de indicadores |
| `Lista18` | `PA.java` | Progressão Aritmética |
| `Lista19` | `PG.java` | Progressão Geométrica |
| `Lista20` | `Tabuada.java` | Geração estruturada de tabuadas |
| `Lista21` | `NumeroPerfeito.java` | Identificação de números perfeitos |

---

## Tecnologias Utilizadas

- **Java (JDK)**
- **Apache Ant / NetBeans** (estrutura de projetos `src/` e `build.xml`)

---

## Como Executar Qualquer Exercício

Você pode abrir qualquer pasta de projeto diretamente no **NetBeans**, **VS Code** (com *Extension Pack for Java*) ou **IntelliJ IDEA**, ou compilar pelo terminal a partir da pasta `src/` do exercício desejado:

```bash
cd ExemploEncapsulamento1/src
javac teste/App.java exemploencapsulamento1/*.java
java teste.App
```
