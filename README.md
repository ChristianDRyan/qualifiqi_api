# QualifiQI — API

API REST do QualifiQI, plataforma para divulgar cursos gratuitos de qualificação profissional, presenciais e on-line. Usuários se cadastram, publicam cursos que encontraram, buscam oportunidades e salvam os cursos que querem fazer depois.

> "A aplicação visa trazer educação de qualidade e gratuita, tanto presencialmente quanto on-line, democratizando o acesso a sabedoria para que cada vez mais as pessoas consigam se qualificar, melhorando suas carreiras e até mesmo dando início nelas."

Projeto final do **Programa Transforma Futuros (RECODE)** — **ODS 4: Educação de Qualidade**.

O front-end (React + Vite) está em [qualifiqi](https://github.com/ChristianDRyan/qualifiqi).

## Tecnologias

| Tecnologia | Versão | Para que serve |
|---|---|---|
| Java | 21 | Linguagem da API |
| Spring Boot | 4.2.0 | Framework principal |
| Spring Web MVC | — | Rotas REST |
| Spring Data JPA | — | Acesso ao banco com repositórios |
| Hibernate | 7 | ORM: converte classes `@Entity` em tabelas |
| Spring Security | — | CORS e criptografia de senhas (BCrypt) |
| MySQL Connector/J | — | Driver de conexão com o MySQL |
| Jackson | — | Conversão de objetos Java para JSON |
| Maven (`mvnw`) | — | Dependências e build |
| JUnit / Spring Boot Test | — | Testes automatizados |

## Banco de dados

- **MySQL 8**, banco `qualifi_qi`
- Tabelas: `users`, `courses`, `saved_courses`
- As tabelas são criadas pelo Java na primeira execução (`spring.jpa.hibernate.ddl-auto=update`).

## Endpoints

Base: `http://localhost:8080`

### Usuários — `/api/users`

| Método | Rota | O que faz |
|---|---|---|
| GET | `/api/users` | Lista os usuários |
| POST | `/api/users` | Cria um usuário (cadastro) |
| POST | `/api/users/login` | Login (e-mail + senha) |
| PUT | `/api/users/{id}` | Atualiza o perfil |
| DELETE | `/api/users/{id}` | Exclui a conta (remove também os cursos publicados e os cursos salvos do usuário) |

### Cursos — `/api/courses`

| Método | Rota | O que faz |
|---|---|---|
| GET | `/api/courses` | Lista os cursos |
| POST | `/api/courses` | Publica um curso |
| PUT | `/api/courses/{id}` | Edita um curso |
| DELETE | `/api/courses/{id}` | Exclui um curso |

### Cursos salvos — `/api/saved-courses`

| Método | Rota | O que faz |
|---|---|---|
| GET | `/api/saved-courses/user/{userId}` | Lista os cursos salvos do usuário |
| GET | `/api/saved-courses/user/{userId}/cursos` | Lista os cursos (detalhes) salvos do usuário |
| POST | `/api/saved-courses` | Salva um curso |
| DELETE | `/api/saved-courses/{id}` | Remove um curso salvo |

## Como rodar

### Pré-requisitos

- Java 21 (JDK)
- MySQL 8 rodando na porta 3306
- Maven Wrapper já incluso (`mvnw` / `mvnw.cmd`) — não precisa instalar o Maven

### Passo 0: banco de dados

1. Crie o banco (se ainda não existir):

```sql
CREATE DATABASE IF NOT EXISTS qualifi_qi;
```

2. Em `src/main/resources/application.properties`, confira os dados do MySQL:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/qualifi_qi?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo
spring.datasource.username=root
spring.datasource.password=SUA_SENHA
spring.jpa.hibernate.ddl-auto=update
```

**Atenção:** não suba o `application.properties` com a senha real do MySQL para o GitHub. Confira se ele está no `.gitignore`.

3. Se o banco for recriado do zero, aplique também a restrição que impede favoritos repetidos:

```sql
USE qualifi_qi;
ALTER TABLE saved_courses ADD CONSTRAINT uk_saved_user_course UNIQUE (user_id, course_id);
```

### Passo 1: subir a API

Na pasta do projeto:

```bash
./mvnw spring-boot:run
```

No Windows, use `mvnw.cmd spring-boot:run` ou rode pelo IDE. Aguarde a linha `Started ApiApplication`.

### Passo 2: testar

```bash
curl http://localhost:8080/api/courses
```

Deve retornar uma lista JSON (pode ser `[]` se ainda não houver cursos).

## Estrutura do projeto

```
qualifiqi_api/
├── src/main/java/com/netzlin/qualifiqi/api/
│   ├── controller/  # CourseController, UsersController, SavedCourseController
│   ├── model/       # User, Course, SavedCourse (+ Requests)
│   ├── repository/  # UserRepository, CourseRepository, SavedCourseRepository
│   ├── ApiApplication.java
│   └── SecurityConfig.java   # CORS + BCrypt
├── src/main/resources/application.properties
└── pom.xml
```

## Acesso externo

O acesso externo é feito pelo front, via ngrok — veja o README do [qualifiqi](https://github.com/ChristianDRyan/qualifiqi). A API não precisa de túnel próprio: o Vite repassa `/api` para `http://localhost:8080`.

## Problemas comuns

| Sintoma | Causa provável | Solução |
|---|---|---|
| Lista de cursos vazia no front | Java ou MySQL parados | Suba a API e teste `curl http://localhost:8080/api/courses` |
| Erro 500 ao excluir a conta | Vínculos em `saved_courses` | A exclusão já limpa os salvos e os cursos do usuário antes de apagar a conta |
| Erro 500 ao salvar curso repetido | Restrição única ainda não criada | Aplique o `ALTER TABLE` do Passo 0 |
| "Email ou senha incorretos" no login | Senha digitada diferente da cadastrada | Confira o usuário no MySQL e use a mesma senha |

## Autor

Christian Souza — [ChristianDRyan](https://github.com/ChristianDRyan)
