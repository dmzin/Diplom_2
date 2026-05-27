# Diplom_2 — API автотесты для Stellar Burgers

Набор автоматизированных API-тестов для сервиса космической бургерной [Stellar Burgers](https://stellarburgers.education-services.ru/).

## Стек технологий

| Технология | Версия |
|---|---|
| Java | 11 |
| Maven | 3.8+ |
| JUnit | 4.13.2 |
| REST Assured | 5.3.1 |
| Allure | 2.21.0 |
| Lombok | 1.18.28 |
| JavaFaker | 1.0.2 |
| Apache HttpClient | 4.5.14 |

## Документация API

[Api-Stellar_Burgers.pdf](Api-Stellar_Burgers.pdf)

## Структура проекта

```
src/main/java/
  model/         — POJO-модели (User, UserCredentials, Order)
  data/          — тестовые данные (Constants, UserData, OrderData)
  steps/         — обёртки API-запросов (UserSteps, OrderSteps)
src/test/java/
  CreateUserTest.java   — тесты регистрации пользователя
  LoginUserTest.java    — тесты авторизации
  CreateOrderTest.java  — тесты создания заказа
```

## Запуск тестов

```bash
mvn clean test
```

## Allure-отчёт

После запуска тестов сгенерировать отчёт:

```bash
mvn allure:report
```

Отчёт доступен в `target/site/allure-maven-plugin/index.html`.

## Тест-кейсы

### Создание пользователя
- уникальный пользователь → 200
- дубликат → 403
- без email / password / name → 403

### Логин пользователя
- существующий пользователь → 200
- неверный email / пароль / оба → 401

### Создание заказа
- с авторизацией + ингредиенты → 200
- без авторизации → 200
- без поля ingredients → 400
- неверный хеш ингредиента → 400
