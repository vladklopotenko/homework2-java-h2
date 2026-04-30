# Домашнє завдання №2 — Java + JDBC + H2

Проєкт створює H2 базу даних, ініціалізує таблиці, наповнює їх тестовими даними та виконує SELECT-запити через JDBC.

## Запуск

```bash
./gradlew run
```

Або окремі класи:

```bash
./gradlew run --args="init"
./gradlew run --args="populate"
./gradlew run --args="query"
```

## Що є в проєкті

- `Database` — singleton для підключення до H2.
- `DatabaseInitService` — виконує `sql/init_db.sql`.
- `DatabasePopulateService` — виконує `sql/populate_db.sql`.
- `DatabaseQueryService` — повертає результати SELECT-запитів як Java-об'єкти.
- SQL-файли лежать у директорії `sql`.
- Параметризовані запити виконуються через `PreparedStatement`.
