# Projeto iPhone - Modelagem em Java

## Descrição

Este projeto apresenta uma modelagem orientada a objetos em Java dos componentes principais do **iPhone 7**, implementando de forma simplificada as funcionalidades de **Reprodutor Musical**, **Aparelho Telefônico** e **Navegador na Internet**. O projeto demonstra conceitos fundamentais de Programação Orientada a Objetos (POO), incluindo interfaces, implementações concretas, composição e o padrão de design Facade.

## Funcionalidades Implementadas

### 1. Reprodutor Musical
Simula as funcionalidades básicas de um player de música:
- `tocar()` - Inicia a reprodução da música selecionada
- `pausar()` - Pausa a reprodução atual
- `selecionarMusica(String musica)` - Seleciona uma música para reprodução

### 2. Aparelho Telefônico
Simula as funcionalidades básicas de um telefone:
- `ligar(String numero)` - Realiza uma ligação para o número especificado
- `atender()` - Atende uma chamada recebida
- `iniciarCorreioVoz()` - Acessa o correio de voz

### 3. Navegador na Internet
Simula as funcionalidades básicas de um navegador web:
- `exibirPagina(String url)` - Exibe uma página web
- `adicionarNovaAba()` - Adiciona uma nova aba ao navegador
- `atualizarPagina()` - Atualiza a página atual

## Estrutura do Projeto

```
iphone-project/
├── src/
│   └── com/
│       └── iphone/
│           ├── interfaces/
│           │   ├── ReprodutorMusical.java
│           │   ├── AparelhoTelefonico.java
│           │   └── NavegadorInternet.java
│           ├── implementacoes/
│           │   ├── ReprodutorMusicalImpl.java
│           │   ├── AparelhoTelefonicoImpl.java
│           │   └── NavegadorInternetImpl.java
│           └── dispositivo/
│               ├── iPhone.java
│               └── Main.java
├── bin/
│   └── (arquivos .class compilados)
├── docs/
│   ├── diagrama-uml.puml
│   └── diagrama-uml.png
├── README.md
└── ARQUITETURA.md
```

## Diagrama UML

O diagrama UML completo do projeto está disponível em `docs/diagrama-uml.png` e ilustra:
- As três interfaces principais
- As implementações concretas de cada interface
- A classe `iPhone` que agrega todas as funcionalidades
- Os relacionamentos entre as classes (implementação, composição e uso)

![Diagrama UML](docs/diagrama-uml.png)

## Tecnologias Utilizadas

- **Linguagem**: Java 17
- **Paradigma**: Programação Orientada a Objetos (POO)
- **Padrões de Design**: Interface, Composition, Facade
- **Diagrama**: PlantUML

## Como Compilar

Para compilar o projeto, execute o seguinte comando na raiz do projeto:

```bash
javac -d bin -sourcepath src src/com/iphone/dispositivo/Main.java
```

Este comando irá:
- Compilar todos os arquivos `.java` necessários
- Gerar os arquivos `.class` no diretório `bin/`
- Manter a estrutura de pacotes

## Como Executar

Após a compilação, execute o projeto com o comando:

```bash
java -cp bin com.iphone.dispositivo.Main
```

## Exemplo de Saída

```
📱 iPhone 7 inicializado com sucesso!
✨ Todas as funcionalidades estão prontas para uso.

==================================================
📱 Informações do Dispositivo
==================================================
Modelo: iPhone 7
Funcionalidades:
  ✓ Reprodutor Musical
  ✓ Aparelho Telefônico
  ✓ Navegador Internet
==================================================

==================================================
  TESTANDO REPRODUTOR MUSICAL
==================================================

[REPRODUTOR MUSICAL]
🎵 Música selecionada: Bohemian Rhapsody - Queen

[REPRODUTOR MUSICAL]
▶️  Reproduzindo: Bohemian Rhapsody - Queen

[REPRODUTOR MUSICAL]
⏸️  Música pausada: Bohemian Rhapsody - Queen

...
```

## Conceitos de POO Aplicados

### 1. **Abstração**
As interfaces (`ReprodutorMusical`, `AparelhoTelefonico`, `NavegadorInternet`) definem contratos abstratos que especificam o comportamento esperado sem revelar detalhes de implementação.

### 2. **Encapsulamento**
As implementações concretas encapsulam o estado interno (atributos privados) e expõem apenas métodos públicos para interação.

### 3. **Interface Segregation Principle (ISP)**
Cada interface é específica e focada em uma única responsabilidade, evitando interfaces "gordas" que forçariam classes a implementar métodos desnecessários.

### 4. **Composition over Inheritance**
A classe `iPhone` utiliza composição (contém instâncias das implementações) ao invés de herança, proporcionando maior flexibilidade e manutenibilidade.

### 5. **Facade Pattern**
A classe `iPhone` atua como uma fachada, fornecendo uma interface unificada e simplificada para todas as funcionalidades do dispositivo.

## Estrutura das Classes

### Interfaces
- **ReprodutorMusical**: Define o contrato para funcionalidades de reprodução de música
- **AparelhoTelefonico**: Define o contrato para funcionalidades telefônicas
- **NavegadorInternet**: Define o contrato para funcionalidades de navegação web

### Implementações
- **ReprodutorMusicalImpl**: Implementa a lógica de reprodução de música
- **AparelhoTelefonicoImpl**: Implementa a lógica de chamadas telefônicas
- **NavegadorInternetImpl**: Implementa a lógica de navegação web

### Classe Principal
- **iPhone**: Agrega todas as funcionalidades através de composição e implementa as três interfaces
- **Main**: Classe de demonstração que testa todas as funcionalidades

## Extensibilidade

O projeto foi desenvolvido com foco em extensibilidade:

1. **Novas funcionalidades**: Podem ser adicionadas criando novas interfaces e implementações
2. **Diferentes implementações**: As interfaces permitem múltiplas implementações sem afetar o código cliente
3. **Novos dispositivos**: Outros dispositivos podem ser criados reutilizando as mesmas interfaces e implementações

---

Desenvolvido por **Leonardo Santana de Souza Ramos.**

