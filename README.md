# Sistema de Controle de Cursos - DESAFIO FINAL

Desafio final do módulo **Back-end – Java e Banco de Dados**: uma aplicação de console em Java que gerencia **alunos**, **cursos** e **matrículas**, com persistência em **PostgreSQL** via **JPA (Hibernate)**.

> Os demais diretórios no repositório são práticas opcionais desenvolvidas ao longo do **Módulo 5 - 3035 Teach** e não interferem no funcionamento do projeto final a seguir descrito e explicado.

---

## 📌 Sobre o desafio

O enunciado (disponível em [`Instructions-Final-Challenge.pdf`](Instructions-Final-Challenge.pdf)) propõe que você assuma o papel de desenvolvedor de uma escola de cursos livres. A missão é construir o **módulo inicial** de um sistema de gestão: simples, funcional e preparado para evoluir (certificados, controle de presença, gestão financeira etc.).

O objetivo é consolidar, na prática:

- Orientação a objetos em Java;
- Modelagem relacional e cardinalidade (`ManyToOne` / `OneToMany`);
- Mapeamento objeto-relacional com JPA e criação das tabelas por anotações;
- Operações de CRUD, consultas JPQL e conceitos básicos de SQL;
- Interface simples via console (menus com `Scanner`).

### Funcionalidades implementadas

**Obrigatórias**

- [x] Cadastrar alunos, cursos e matrículas
- [x] Listar alunos e cursos
- [x] Listar todas as matrículas, com nome do aluno e nome do curso
- [x] Buscar aluno por e-mail (ou parte dele)
- [x] Buscar curso por nome (ou parte dele)

**Bônus**

- [x] **Relatório de engajamento**: para cada curso, mostra o total de alunos matriculados, a idade média dos alunos e a quantidade de matrículas feitas nos últimos 30 dias

---

## 🛠️ Tecnologias

| Tecnologia | Versão | Uso |
|---|---|---|
| Java (JDK) | 25 (configurado no `pom.xml`) | Linguagem |
| Maven | 3.9+ | Build e gerenciamento de dependências |
| Hibernate ORM (`hibernate-core`) | 7.4.17.Final | Implementação do JPA |
| PostgreSQL | 14+ (recomendado 16 ou 17) | Banco de dados |
| Driver JDBC PostgreSQL | 42.7.15 | Conexão com o banco |

> As bibliotecas (Hibernate e driver do PostgreSQL) são baixadas automaticamente pelo Maven. Você **não** precisa instalá-las manualmente.

---

## ✅ Pré-requisitos

Antes de começar, tenha instalado:

1. **Git** – para clonar o repositório, caso não opte por baixar o .zip.
2. **JDK 25** – confira com `java -version`
   - O projeto está configurado para Java 25 (`maven.compiler.source` e `maven.compiler.target` no `pom.xml`).
   - O código usa `List.getLast()`, que exige no mínimo o Java 21. Se não puder instalar o JDK 25, é possível alterar essas duas propriedades no `pom.xml` para `21`.
3. **Apache Maven 3.9+** – confira com `mvn -v`
   - Alternativa: abrir o projeto em uma IDE com suporte a Maven (IntelliJ IDEA, Eclipse, VS Code com *Extension Pack for Java*, NetBeans), que já traz o Maven embutido.
4. **PostgreSQL** rodando localmente na porta **5432** (instalação nativa **ou** via Docker, veja abaixo)

---

## 📥 Clonando o projeto

```bash
git clone https://github.com/Ravii-873/Module-5---Back-end---Java-and-Database.git
cd final-challenge
```

---

## 🗄️ Configurando o banco de dados

A aplicação espera encontrar, por padrão, a seguinte configuração (definida em `src/main/resources/META-INF/persistence.xml`):

| Parâmetro | Valor padrão |
|---|---|
| Host / porta | `localhost:5432` |
| Banco | `final_challenge_db` |
| Usuário | `postgres` |
| Senha | `root` |

### 1. Criar o banco de dados

Somente o **banco** precisa ser criado manualmente. As **tabelas** (`students`, `courses` e `enrollments`) são criadas automaticamente pelo Hibernate na primeira execução (`hibernate.hbm2ddl.auto=update`).

O arquivo [`database.sql`](database.sql) já contém o comando necessário:

```sql
CREATE DATABASE final_challenge_db;
```

Execute-o de uma das formas abaixo.

**Opção A – Terminal (`psql`):**

```bash
psql -U postgres -h localhost -f database.sql
```

**Opção B – Cliente gráfico** (pgAdmin, DBeaver, DataGrip etc.): abra o arquivo `database.sql` e execute-o conectado ao servidor.

### 2. (Opcional) Usar outro usuário, senha ou porta

Se o seu PostgreSQL usa credenciais diferentes, edite as propriedades em `src/main/resources/META-INF/persistence.xml`:

```xml
<property name="jakarta.persistence.jdbc.url" value="jdbc:postgresql://localhost:5432/final_challenge_db"/>
<property name="jakarta.persistence.jdbc.user" value="postgres"/>
<property name="jakarta.persistence.jdbc.password" value="root"/>
```

---

## ▶️ Executando a aplicação

Com o PostgreSQL ativo e o banco `final_challenge_db` criado, na raiz do projeto (`final-challenge/`):

### Via terminal (Maven)

```bash
mvn compile exec:java -Dexec.mainClass=dev.ravi.Main
```

Na primeira execução o Maven baixa as dependências, então pode demorar um pouco. Para apenas compilar e conferir se está tudo certo:

```bash
mvn clean compile
```

### Via IDE

1. Importe o projeto como **projeto Maven** (aguarde o download das dependências).
2. Verifique se o **JDK do projeto** está configurado para a versão do `pom.xml` (25).
3. Abra a classe `src/main/java/dev/ravi/Main.java` e execute o método `main`.

---

## 💻 Como usar

Ao iniciar, a aplicação exibe um menu interativo no console. Digite o número da opção e pressione **Enter**.

```
====== Controle de cursos ======
~~~ Escolha um gerenciamento ~~~
1. Gerenciar cursos
2. Gerenciar alunos
3. Gerenciar matrículas
4. Relatório de engajamento
0. Sair
```

| Menu | Opções |
|---|---|
| **1. Gerenciar cursos** | Cadastrar curso (nome, descrição, carga horária) · Listar cursos · Buscar cursos pelo nome (ou parte dele) |
| **2. Gerenciar alunos** | Cadastrar aluno (nome, e-mail, data de nascimento) · Listar alunos · Buscar alunos por e-mail (ou parte dele) |
| **3. Gerenciar matrículas** | Matricular aluno em um curso (escolhendo os IDs) · Listar matrículas (com dados do aluno e do curso) |
| **4. Relatório de engajamento** | Total de alunos, idade média e matrículas nos últimos 30 dias, por curso |

### Fluxo sugerido para testar

1. Cadastre pelo menos **um curso** (menu 1) e **um aluno** (menu 2).
2. Faça uma **matrícula** (menu 3), informando o ID do aluno e o ID do curso exibidos nas listagens.
3. Liste as matrículas e gere o **relatório de engajamento** (menu 4).

> A data da matrícula é registrada automaticamente com a data atual.

---

## 🧩 Modelo de dados

O enunciado usa nomes em português; no código, as entidades foram nomeadas em inglês:

| Enunciado | Entidade no código | Campos |
|---|---|---|
| Aluno | `Students` | `id`, `name`, `email`, `birthdate` |
| Curso | `Courses` | `id`, `name`, `description`, `courseHours` |
| Matrícula | `Enrollments` | `id`, `student`, `course`, `date` |

**Relacionamentos:** uma matrícula pertence a **um** aluno e a **um** curso (`@ManyToOne`); um aluno e um curso podem ter **várias** matrículas (`@OneToMany`). Assim, alunos e cursos se relacionam em **muitos-para-muitos** por meio da tabela de matrículas.

---

## 📁 Estrutura do projeto

```
final-challenge/
├── database.sql                       # Script de criação do banco
├── Instructions-Final-Challenge.pdf   # Enunciado do desafio
├── pom.xml                            # Dependências e versão do Java
└── src/main/
    ├── java/dev/ravi/
    │   ├── Main.java                  # Ponto de entrada e menu principal
    │   ├── Utilities.java             # Leitura e validação de entradas (Scanner)
    │   ├── model/                     # Entidades JPA: Students, Courses, Enrollments
    │   ├── management/                # Menus e regras: ManageStudents, ManageCourses,
    │   │                              #   ManageEnrollments, EngagementReport
    │   └── dto/
    │       └── EngagementReportDTO.java   # Dados agregados do relatório
    └── resources/META-INF/
        └── persistence.xml            # Configuração do JPA e da conexão com o banco
```

---

## 🩺 Solução de problemas

| Problema | Causa provável | O que fazer |
|---|---|---|
| `Connection refused` / `Unable to connect` | PostgreSQL não está rodando ou está em outra porta | Inicie o serviço do PostgreSQL (ou o contêiner Docker) e confira a porta `5432` |
| `database "final_challenge_db" does not exist` | O banco não foi criado | Execute o `database.sql` (veja a seção de banco de dados) |
| `password authentication failed for user "postgres"` | Usuário ou senha diferentes do padrão | Ajuste `user` e `password` no `persistence.xml` |
| `release version 25 not supported` / `invalid target release` | JDK instalado é anterior ao 25 | Instale o JDK 25 ou ajuste a versão no `pom.xml` (mínimo 21) |
| `mvn: command not found` | Maven não instalado ou fora do `PATH` | Instale o Maven ou execute pela IDE |
| `Table ... doesn't exist` / tabelas ausentes | Falha na conexão durante a primeira execução | Corrija a conexão e rode novamente; o Hibernate cria as tabelas no início |

---

## 📚 Conteúdos aplicados

Java · Orientação a objetos · JPA / Hibernate · JPQL · PostgreSQL · Maven · Modelagem relacional · Aplicação de console com `Scanner`