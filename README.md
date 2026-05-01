## Опис

Веб-додаток, що реалізує функціонал простого
блогу для користувачів, які можуть авторизуватися,
створювати пости, оновлювати особистий профіль та
писати коментарі.

---

## Використані технології

- Java 17
- Spring Boot 3.2.5
- Spring Web (MVC, REST)
- Spring Security 
- Spring Data JPA (Hibernate)
- Thymeleaf 
- H2 Database

---

## Запуск додатку

```bash
# Клонування репозиторію
git clone https://github.com/julkabar/STA.git
cd STA

# Активізація серверу
mvn spring-boot:run

# Перевірка роботи додатку
http://localhost:8080

# Перегляд змісту бази даних
http://localhost:8080/h2-console

# Зупинка серверу
Ctrl + C
```

---

## Структура проєкту

```bash
src/
├─ main/
│   ├─ java/yyb/julkabar/
│   │   ├─ BlogApplication.java   # Головний клас Spring Boot
│   │   ├─ model/                 # JPA (User, Post, Comment)
│   │   ├─ repository/            # JpaRepository
│   │   ├─ controller/            # Контролери MVC
│   │   ├─ config/                # SecurityConfig, LoadData, CustomUserDetailsService
│   └─ resources/
│       ├─ templates/             # HTML-сторінки
│       └─ application.properties
└─ test/
```
---

## Ендпоїнти

- **Авторизація:**

  - GET  /login – відкриття форми логіну;
  - POST /login – виконання логіну;
  - GET  /register – відкриття сторінки реєстрації;
  - POST /register – реєстрація нового користувача;
  - GET  /forgot-password – відкриття сторінки відновлення паролю;
  - POST /forgot-password – генерація токену для відновлення паролю;
  - GET  /reset-password/{token} – відкриття сторінка для скидання паролю.

- **Профіль:**

  - GET  /profile – відкриття сторінки профілю користувача;
  - POST /profile – оновлення даних профілю.

- **Пости:**

  - GET  / – відкриття головної сторінки зі списком постів;
  - GET  /post/{id} – відкриття сторінки обраного поста;
  - POST /post – створення нового поста.

- **Коментарі:**

  - POST /comment – додавання коментаря до поста.