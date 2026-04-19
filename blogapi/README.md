Blog API

REST API для блога с регистрацией, JWT-авторизацией, постами и комментариями.

---

Возможности:

- Регистрация и вход пользователей
- Генерация JWT-токена при входе
- Создание и получение постов
- Добавление комментариев к постам
- In-memory база данных H2 (для быстрого тестирования)

---

Технологии:

- Java 17
- Spring Boot 3.2.0
- Spring Web
- Spring Data JPA
- Spring Security
- JWT (jjwt 0.9.1)
- H2 Database (in-memory)
- Lombok
- Maven

---

Вариант 1: IntelliJ IDEA (рекомендуется)
1. Откройте папку проекта в IntelliJ IDEA.
2. Запустите главный класс `B`.
3. Готово!

H2 Console (для просмотра базы)
Открой в браузере:
http://localhost:8080/h2-console

JDBC URL: jdbc:h2:mem:testdb