# FórumHub (Spring Boot 3 + Java 17)

Projeto base completo para você subir no GitHub e evoluir durante o challenge.

---

## Prints do Projeto

### Estrutura do Projeto
![Estrutura do Projeto](docs/img/estrutura-projeto.png)

### Testando no Insomnia
![Insomnia - POST tópico](docs/img/insomnia-post.png)

### Listagem de Tópicos
![Insomnia - GET tópicos](docs/img/insomnia-get.png)

---

## Tecnologias
- Java 17+
- Spring Boot 3
- Maven 4
- Spring Web, Validation, Data JPA, Security
- Flyway (migrations)
- MySQL 8+
- Lombok, DevTools

## Como rodar
1. Configure o **MySQL** e crie um banco (ex.: `forumhub`).  
2. Ajuste `src/main/resources/application.properties` com sua URL, usuário e senha do banco.  
3. Rode:
```bash
mvn spring-boot:run
```
> O Flyway criará a tabela `topics` automaticamente.

## Endpoints principais
- `POST /api/topics` – cria tópico
- `GET /api/topics` – lista tópicos (pagina e ordena)
- `GET /api/topics/{id}` – busca por id
- `PUT /api/topics/{id}` – atualiza
- `DELETE /api/topics/{id}` – remove

### Exemplo de `POST /api/topics`
```json
{
  "titulo": "Erro ao compilar projeto",
  "mensagem": "Alguém pode ajudar?",
  "autor": "Camila",
  "curso": "Java",
  "status": "ABERTO"
}
```

---

## Segurança
Por padrão, a configuração libera todos os endpoints (útil para desenvolvimento).  
Se quiser exigir autenticação, ajuste `SecurityConfig`.

## Estrutura
```
forumhub
 ├─ pom.xml
 ├─ src
 │  ├─ main
 │  │  ├─ java/com/example/forumhub
 │  │  └─ resources
 │  └─ test
 └─ docs/img (adicione prints aqui)
```

## Licença
MIT
