# To-Do App (Spring Boot + MongoDB)

A basic to-do list app with a REST API backend and a small built-in web UI.

## Prerequisites

- Java 17+
- MongoDB running locally on port 27017 (or update `application.properties`)
- IntelliJ IDEA (Community or Ultimate)

## Run MongoDB

If you have Docker:

```bash
docker run -d -p 27017:27017 --name todo-mongo mongo:7
```

Otherwise install MongoDB Community Server and make sure it's running.

## Open and run in IntelliJ

1. File → Open → select this `todo-app` folder.
2. Let Maven finish downloading dependencies (bottom-right progress bar).
3. Open `src/main/java/com/example/todo/TodoApplication.java`.
4. Click the green ▶ run icon next to the `main` method.
5. Once it starts, open **http://localhost:8080** in your browser — that's the UI.

## Try the API directly

Open `requests.http` in IntelliJ (it has a built-in HTTP client — click the ▶
next to each request) or use curl:

```bash
curl http://localhost:8080/api/todos

curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn Spring Boot"}'
```

## Project layout

```
model/       Todo document (maps to the "todos" MongoDB collection)
repository/  TodoRepository — Spring Data MongoDB CRUD, no implementation needed
service/     TodoService — business logic sits between controller and repository
controller/  TodoController — REST endpoints (GET/POST/PUT/PATCH/DELETE)
exception/   Custom exception + global handler for clean error responses
resources/static/index.html   Minimal frontend calling the API with fetch()
```

## Endpoints

| Method | Path                     | Description               |
|--------|--------------------------|----------------------------|
| GET    | /api/todos               | List all todos             |
| GET    | /api/todos?completed=true| Filter by completion status|
| GET    | /api/todos/{id}          | Get one todo               |
| POST   | /api/todos               | Create a todo (`{"title": "..."}`) |
| PUT    | /api/todos/{id}          | Update title/completed     |
| PATCH  | /api/todos/{id}/toggle   | Flip completed status      |
| DELETE | /api/todos/{id}          | Delete a todo              |

## Next steps to extend it

- Add due dates and priority levels to `Todo`
- Add pagination (`Pageable` in the repository/controller)
- Add `@SpringBootTest` slices with an embedded Mongo (Flapdoodle) or Testcontainers
- Swap the static HTML frontend for React/Vue if you want a richer UI
