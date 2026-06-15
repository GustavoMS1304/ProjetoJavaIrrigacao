# Sistema de Balanço Hídrico e Irrigação

Projeto da disciplina **Programação Avançada** (UniCesumar), baseado no artigo:

> PAPAJORGJI, P.; SHATAR, T. M.; BECK, H. W.; SCHOLBERG, J. M.
> *A UML-based structural study of irrigation-scheduling and water-balance models*.
> ASAE Meeting Paper No. 023026, 2002.

O artigo propõe modelar, com **UML**, sistemas de balanço hídrico e agendamento de
irrigação. Este projeto implementa em **Java** as classes do diagrama UML do artigo
(com nomes em português) e adiciona interface gráfica e persistência.

## Requisitos atendidos

| Requisito do trabalho        | Onde está no código                                            |
|------------------------------|---------------------------------------------------------------|
| **POO**                      | Pacote `modelo` (entidades, encapsulamento, relacionamentos, métodos de cálculo) |
| **JPA**                      | `dao/CelulaDAO`, `dao/JPAUtil`, `resources/META-INF/persistence.xml` |
| **JDBC**                     | `jdbc/RelatorioJDBC` (SQL puro com JOIN)                        |
| **Interface gráfica (Swing)**| Pacote `visao` (`JanelaPrincipal`, `CelulaFormDialog`)        |
| **Persistência funcional**   | Banco **H2** em arquivo (pasta `./data`) — sobrevive ao fechar o app |
| **Operações básicas (CRUD)** | Botões da janela: Novo, Editar, Remover, e a tabela de listagem |
| **Compila e executa**        | Projeto Maven; ver instruções abaixo                           |

## Classes do artigo (nome original → nome no código)

| Artigo (UML)   | Classe Java       |
|----------------|-------------------|
| Weather        | `Clima`           |
| Plant          | `Planta`          |
| SoilProfile    | `PerfilSolo`      |
| SoilLayer      | `CamadaSolo`      |
| GroundWater    | `AguaSubterranea` |
| Cell           | `Celula`          |

O cálculo de evapotranspiração (papel da `SoilPlantAtmosphere` no artigo) está em
`servico/BalancoHidricoServico`.

## Tecnologias

- Java 21 (compatível com 17+)
- Maven
- Hibernate 6.4 (implementação JPA)
- Banco H2 (embutido, em arquivo)
- Swing (interface gráfica, parte do próprio JDK)

## Como executar

### Pré-requisito
Ter o **JDK 17 ou superior** instalado.

### Opção A — Pela IDE (mais fácil)
1. Abra a pasta do projeto na IDE (IntelliJ, Eclipse ou NetBeans) como **projeto Maven**.
2. Aguarde a IDE baixar as dependências (precisa de internet na primeira vez).
3. Rode a classe `br.com.unicesumar.irrigacao.Principal`.

### Opção B — Pelo terminal (com Maven instalado)
```bash
mvn compile exec:java
```

Na primeira execução o programa cria o banco, carrega dois exemplos
(milho e soja) e abre a **janela principal**. Os dados ficam salvos na pasta
`data/` e continuam disponíveis nas próximas execuções (prova da persistência).

## Interface (Swing)

A janela principal mostra uma **tabela** com as células cadastradas e botões:

```
Novo            -> abre o formulario para cadastrar uma celula (JPA)
Editar          -> edita a celula selecionada (JPA)
Remover         -> exclui a celula selecionada (JPA)
Balanco hidrico -> calcula ET0, ETc e o saldo hidrico da celula
Relatorio JDBC  -> abre uma janela com o relatorio em SQL puro (JDBC)
Atualizar       -> recarrega a tabela a partir do banco
```

## Estrutura

```
irrigacao-jpa/
├── pom.xml
├── README.md
└── src/main/
    ├── java/br/com/unicesumar/irrigacao/
    │   ├── Principal.java      (inicia a interface Swing)
    │   ├── modelo/             (POO: Clima, Planta, PerfilSolo, CamadaSolo, AguaSubterranea, Celula)
    │   ├── dao/                (JPA: JPAUtil, CelulaDAO)
    │   ├── jdbc/               (JDBC: RelatorioJDBC)
    │   ├── servico/            (regra de negocio: BalancoHidricoServico)
    │   └── visao/              (Swing: JanelaPrincipal, CelulaFormDialog, DadosExemplo)
    └── resources/META-INF/persistence.xml
```
