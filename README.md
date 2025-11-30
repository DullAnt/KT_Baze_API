# Ktor REST API Server

REST API сервер на Ktor с JSON-сериализацией.

## Технологии

- **Ktor** 2.3.7 - веб-фреймворк
- **Netty** - сервер
- **kotlinx.serialization** - JSON сериализация
- **ContentNegotiation** - автоматическая сериализация/десериализация
- **Gradle Kotlin DSL** - система сборки

## Запуск

```bash
./gradlew run
```

Сервер запустится на http://localhost:8080

## API Endpoints

### Информация об API
```
GET /
```

### Задачи (Tasks)

| Метод  | URL                    | Описание                          |
|--------|------------------------|-----------------------------------|
| GET    | /api/tasks             | Получить все задачи               |
| GET    | /api/tasks?completed=  | Фильтр по статусу (true/false)    |
| GET    | /api/tasks?search=     | Поиск по тексту (query параметр)  |
| GET    | /api/tasks/{id}        | Получить задачу по ID (path)      |
| POST   | /api/tasks             | Создать новую задачу              |
| DELETE | /api/tasks/{id}        | Удалить задачу по ID              |

## Примеры запросов

### Получить все задачи
```bash
curl http://localhost:8080/api/tasks
```

### Получить задачу по ID (path параметр)
```bash
curl http://localhost:8080/api/tasks/1
```

### Фильтр по статусу (query параметр)
```bash
curl "http://localhost:8080/api/tasks?completed=true"
```

### Поиск (query параметр)
```bash
curl "http://localhost:8080/api/tasks?search=Ktor"
```

### Создать задачу (POST)
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Новая задача","description":"Описание задачи"}'
```

### Удалить задачу (DELETE)
```bash
curl -X DELETE http://localhost:8080/api/tasks/1
```

## HTTP-коды ответов

| Код | Описание                          |
|-----|-----------------------------------|
| 200 | OK - успешный запрос              |
| 201 | Created - ресурс создан           |
| 400 | Bad Request - некорректный запрос |
| 404 | Not Found - ресурс не найден      |
| 500 | Internal Server Error             |

## Структура проекта

```
src/main/kotlin/com/example/
├── Application.kt          # Точка входа
├── models/
│   └── Models.kt           # Data классы с @Serializable
├── plugins/
│   ├── Plugins.kt          # ContentNegotiation, StatusPages
│   └── Routing.kt          # Конфигурация маршрутов
├── repository/
│   └── TaskRepository.kt   # In-memory хранилище
└── routes/
    └── TaskRoutes.kt       # GET, POST, DELETE endpoints
```
