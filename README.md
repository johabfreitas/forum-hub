# Forum API (Spring Boot 3 + JWT)

## Como rodar

1. Requisitos: Java 17+, Maven 3.9+
2. Dentro da pasta do projeto:
```bash
mvn spring-boot:run
```
3. H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:forumdb`)

## Endpoints principais

- `POST /auth/register` – body: `{ "username": "alice", "password": "123" }`
- `POST /auth/login` – body: `{ "username": "alice", "password": "123" }` ⇒ retorna `{ "token": "..." }`
- Usar o token como `Authorization: Bearer <token>`

### Tópicos
- `GET /topics`
- `GET /topics/{id}`
- `POST /topics` – body: `{ "title": "Titulo", "content": "Conteúdo" }`
- `PUT /topics/{id}`
- `DELETE /topics/{id}`

### Respostas
- `GET /topics/{topicId}/replies`
- `POST /topics/{topicId}/replies` – body: `{ "content": "Minha resposta" }`
