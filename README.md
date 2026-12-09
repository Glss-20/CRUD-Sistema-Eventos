# 🎟️ Sistema de Eventos e Inscrições

Projeto acadêmico que desenvolvi na disciplina de Java da faculdade para colocar em prática os fundamentos da linguagem e da Programação Orientada a Objetos (POO).

A aplicação funciona pelo terminal e permite gerenciar eventos, cadastrar seus organizadores, controlar a ocupação de vagas e registrar participantes. Os dados são armazenados em arquivos de texto.

## Funcionalidades

- **Cadastrar eventos:** informar nome, categoria, local, capacidade, valor do ingresso e dados do organizador.
- **Listar eventos:** consultar código, nome, categoria, local, quantidade de inscritos, capacidade, valor e organizador.
- **Atualizar eventos:** alterar nome, local ou valor do ingresso.
- **Controlar vagas:** incrementar a quantidade de inscritos e impedir novas inscrições quando a capacidade for atingida.
- **Remover eventos:** excluir um evento e seu organizador após confirmação.
- **Cadastrar participantes:** registrar nome, idade e e-mail em arquivo TXT.
- **Persistir dados:** carregar os eventos ao iniciar e salvar as alterações em arquivo.

## Tecnologias e conceitos praticados

O projeto utiliza **Java e sua biblioteca padrão**, sem dependências externas.

- Classes, objetos, construtores e encapsulamento com atributos privados, getters e setters.
- Herança entre `Pessoa` e `Organizador`, com uso de `super`.
- Sobrescrita de `toString()`, `equals()` e `hashCode()`.
- Coleções com `ArrayList`.
- Estruturas condicionais, laços de repetição e menus com `switch`.
- Leitura de entradas pelo terminal com `Scanner`.
- Tratamento de exceções e validação de dados.
- Leitura e escrita de arquivos com `FileReader`, `FileWriter` e `PrintWriter`.
- Fechamento de recursos com `try-with-resources`.
- Operações de CRUD: criar, consultar, atualizar e excluir.

## Classes do projeto

| Classe | Responsabilidade |
| --- | --- |
| `Main` | Exibir o menu, receber entradas, executar as operações e ler e gravar os arquivos. |
| `Evento` | Representar o evento, validar seus dados e controlar a quantidade de participantes e as vagas disponíveis. |
| `Pessoa` | Representar os dados de uma pessoa: nome, idade, e-mail e identificador do ingresso/evento. |
| `Organizador` | Herdar os dados de `Pessoa` e acrescentar cargo e empresa. |

## Como executar

### Requisitos

- **JDK 11 ou superior**, pois o código utiliza `String.isBlank()`.
- Comandos `java` e `javac` disponíveis no terminal.
- Uma IDE Java é opcional.

### Organização dos arquivos

Para utilizar os comandos abaixo, organize os arquivos desta forma, respeitando os pacotes declarados no código:

| Caminho | Descrição |
| --- | --- |
| `src/principal/Main.java` | Classe principal, no pacote `principal`. |
| `src/classes/Evento.java` | Classe de evento, no pacote `classes`. |
| `src/classes/Pessoa.java` | Classe de pessoa, no pacote `classes`. |
| `src/classes/Organizador.java` | Classe de organizador, no pacote `classes`. |
| `eventos.txt` | Dados dos eventos e organizadores, na raiz do projeto. |
| `participantes.txt` | Dados dos participantes, na raiz do projeto. |
| `README.md` | Documentação do projeto, na raiz do projeto. |

### Pelo terminal

Na raiz do projeto, crie a pasta de saída (caso ainda não exista) e compile as classes:

```bash
mkdir out
javac -encoding UTF-8 -d out src/classes/Pessoa.java src/classes/Organizador.java src/classes/Evento.java src/principal/Main.java
```

Em seguida, execute:

```bash
java -cp out principal.Main
```

A pasta `out` armazena os arquivos `.class` gerados na compilação.

Execute o programa **a partir da raiz do projeto**, pois os caminhos dos arquivos TXT são relativos ao diretório de execução.

### Pela IDE

1. Crie ou importe um projeto Java com JDK 11 ou superior.
2. Configure `src` como pasta de código-fonte e distribua as classes nos pacotes `principal` e `classes`, conforme a tabela acima.
3. Mantenha os arquivos TXT na raiz e configure essa pasta como diretório de execução.
4. Execute a classe `principal.Main`.

## Utilização

Ao iniciar, o sistema apresenta as seguintes opções:

| Opção | Ação |
| --- | --- |
| `1` | Cadastrar evento e organizador. |
| `2` | Listar eventos cadastrados. |
| `3` | Atualizar evento ou registrar a ocupação de uma vaga. |
| `4` | Remover evento. |
| `5` | Cadastrar participante. |
| `0` | Salvar e sair. |

**Exemplo de uso:** cadastre um evento pela opção `1`, consulte-o pela opção `2` e utilize a opção `3`, seguida da opção `4` do submenu, para ocupar uma vaga. O sistema recusa a operação quando o evento está lotado.

O valor do ingresso pode ser informado com vírgula ou ponto, como `25,00` ou `25.00`.

### Cadastro de participantes e ocupação de vagas

Na versão atual, essas operações são independentes:

- A opção `5` grava os dados da pessoa em `participantes.txt`, com `idIngresso` igual a `0`, sem vínculo com um evento.
- A opção `3 → 4` aumenta a quantidade de inscritos no evento selecionado, sem identificar a pessoa que ocupa a vaga.

O vínculo entre participante e evento é uma possibilidade de evolução do projeto.

## Armazenamento dos dados

### `eventos.txt`

Cada linha representa um evento e seu organizador, com os campos nesta ordem:

```text
codigo-nome-categoria-capacidade-quantidadeParticipantes-local-valorIngresso-nomeOrganizador-idadeOrganizador-emailOrganizador-cargo-empresa
```

Os registros são carregados ao iniciar. O arquivo é regravado após cadastrar, atualizar ou remover eventos e ao selecionar a opção de sair.

### `participantes.txt`

Cada cadastro acrescenta uma linha ao final do arquivo, no formato:

```text
nome-idade-email-idIngresso
```

Atualmente, o programa grava os participantes, mas não carrega esses registros em uma coleção ao iniciar.

Os arquivos são criados nas respectivas operações de gravação caso ainda não existam. Como o hífen (`-`) é usado como separador, a leitura de entradas pelo terminal substitui esse caractere por espaço.

## Validações implementadas

- Campos obrigatórios de texto não podem ser vazios.
- A idade deve estar entre `0` e `120` anos.
- O código do evento e sua capacidade devem ser maiores que zero.
- A quantidade de participantes deve estar entre zero e a capacidade.
- O valor do ingresso deve ser finito e maior ou igual a zero; `0` representa um evento gratuito.
- Eventos lotados não aceitam incremento de participantes.
- Entradas numéricas inválidas solicitam uma nova tentativa.

## Possíveis melhorias

- Vincular participantes aos eventos e consultar a lista de inscritos.
- Verificar e-mails duplicados antes de salvar um cadastro. A classe `Pessoa` já implementa comparação por e-mail com `equals()` e `hashCode()`, mas o fluxo atual de cadastro ainda não utiliza essa comparação para impedir duplicidades.
- Validar o formato dos e-mails.
- Permitir cancelamento de inscrições e edição dos dados dos participantes.
- Evoluir a persistência para um banco de dados.
- Adicionar testes automatizados e uma interface gráfica ou web.

---

Desenvolvido como atividade acadêmica para praticar Java, orientação a objetos e persistência em arquivos.
