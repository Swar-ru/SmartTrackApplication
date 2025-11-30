# SmartTrack - Backend-сервис для трекинга учебных задач

## 🛠 Технологический стек

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **Spring Security** (JWT аутентификация)
- **PostgreSQL 15**
- **Docker & Docker Compose**
- **Maven**

## 📋 Требования

- Java 17 или выше
- Maven 3.6+
- Docker и Docker Compose

## 🚀 Быстрый старт

### 1. Запуск базы данных через Docker Compose

```bash
docker-compose up -d
```

Эта команда запустит PostgreSQL в контейнере на порту **5433**.

Параметры подключения:
- **Host**: localhost:5433
- **Database**: smarttrack_db
- **Username**: smarttrack_user
- **Password**: smarttrack_password

### 2. Запуск приложения

#### Вариант 1: Через Maven

```bash
mvn spring-boot:run
```

#### Вариант 2: Сборка и запуск JAR

```bash
mvn clean package
java -jar target/SmartTrack-1.0.0.jar
```

Приложение запустится на порту **8080**.

### 3. Проверка работы

После запуска приложение будет доступно по адресу:
- **API**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs**: http://localhost:8080/v3/api-docs

## 📚 Основные эндпоинты API

### 🔐 Аутентификация (доступны без авторизации)

#### Регистрация нового пользователя
```http
POST /api/auth/register
Content-Type: application/json

{
  "email": "user@example.com",
  "password": "password123"
}
```

**Ответ:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "email": "user@example.com",
  "role": "USER"
}
```

#### Авторизация (получение JWT токена)
```http
POST /api/auth/login
Content-Type: application/json

{
  "email": "user@example.com",
  "password": "password123"
}
```

**Ответ:** Аналогичен ответу регистрации

---

### 📝 Работа с задачами (требуется авторизация)

**Важно:** Все запросы требуют заголовок `Authorization: Bearer <ваш_jwt_токен>`

#### Получить все свои задачи
```http
GET /api/tasks
Authorization: Bearer <ваш_jwt_токен>
```

#### Создать задачу
```http
POST /api/tasks
Authorization: Bearer <ваш_jwt_токен>
Content-Type: application/json

{
  "title": "Изучить Spring Boot",
  "description": "Изучить основы Spring Boot и REST API",
  "status": "PLANNED",
  "taskGroupId": 1  // опционально, можно не указывать
}
```

**Статусы задач:**
- `PLANNED` - Запланирована
- `IN_PROGRESS` - В работе
- `DONE` - Сделана

#### Обновить задачу
```http
PUT /api/tasks/{id}
Authorization: Bearer <ваш_jwt_токен>
Content-Type: application/json

{
  "title": "Обновленное название",
  "description": "Обновленное описание",
  "status": "IN_PROGRESS",
  "taskGroupId": 1  // можно изменить или убрать (null)
}
```

#### Удалить задачу
```http
DELETE /api/tasks/{id}
Authorization: Bearer <ваш_jwt_токен>
```

---

### Работа с группами задач (требуется авторизация)

#### Получить все свои группы
```http
GET /api/groups
Authorization: Bearer <ваш_jwt_токен>
```

#### Создать группу
```http
POST /api/groups
Authorization: Bearer <ваш_jwt_токен>
Content-Type: application/json

{
  "name": "Учеба"
}
```

#### Переименовать группу
```http
PUT /api/groups/{id}
Authorization: Bearer <ваш_jwt_токен>
Content-Type: application/json

{
  "name": "Новое название группы"
}
```

#### Удалить группу
```http
DELETE /api/groups/{id}
Authorization: Bearer <ваш_jwt_токен>
```

---

### 👨‍💼 Административные функции (требуется роль ADMIN)

Для доступа к этим эндпоинтам нужна роль `ADMIN`. По умолчанию все пользователи регистрируются с ролью `USER`. Для создания администратора можно:
1. Изменить роль в базе данных напрямую
2. Добавить инициализацию администратора при старте приложения

#### Получить всех пользователей
```http
GET /api/admin/users
Authorization: Bearer <admin_jwt_токен>
```

#### Получить все задачи в системе
```http
GET /api/admin/tasks
Authorization: Bearer <admin_jwt_токен>
```

#### Получить все группы задач
```http
GET /api/admin/groups
Authorization: Bearer <admin_jwt_токен>
```

#### Получить задачи конкретного пользователя
```http
GET /api/admin/users/{userId}/tasks
Authorization: Bearer <admin_jwt_токен>
```

#### Получить статистику
```http
GET /api/admin/statistics
Authorization: Bearer <admin_jwt_токен>
```


## Конфигурация

### Настройки базы данных

Параметры подключения к БД находятся в `src/main/resources/application.yml`:

### Swagger UI

После запуска приложения откройте:
http://localhost:8080/swagger-ui.html
