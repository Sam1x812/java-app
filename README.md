# Java-калькулятор с CI в GitHub Actions

[![Java CI](https://github.com/Sam1x812/java-app/actions/workflows/ci.yml/badge.svg)](https://github.com/Sam1x812/java-app/actions/workflows/ci.yml)

Простое консольное приложение на Java 21 (Maven), покрытое тестами JUnit 5.
Пайплайн GitHub Actions прогоняет тесты, собирает исполняемый jar и публикует его
в артефактах сборки.

## Требования

- JDK 21+
- Maven 3.9+ (или используйте `./mvnw`)

## Сборка и тесты

```bash
mvn test        # запустить тесты
mvn package     # собрать target/java-app-1.0.0.jar
```

## Запуск

```bash
java -jar target/java-app-1.0.0.jar add 2 3
# 2.0000 + 3.0000 = 5.0000

java -jar target/java-app-1.0.0.jar div 1 4
# 1.0000 / 4.0000 = 0.2500
```

Поддерживаемые операции: `add` (`+`), `sub` (`-`), `mul` (`*`), `div` (`/`).

## CI

Workflow: `.github/workflows/ci.yml`, запускается на `push` в `main`/`master`,
на pull request и вручную.

Шаги:

1. checkout репозитория;
2. установка JDK 21 (Temurin) с кэшем Maven;
3. `mvn test` — юнит-тесты;
4. `mvn package` — исполняемый jar;
5. smoke-тест: `java -jar ... add 2 3`;
6. загрузка `java-app-1.0.0.jar` и отчётов surefire в артефакты.

Скачать jar: вкладка **Actions** → выбранный запуск → блок **Artifacts** →
`java-app-jar`.

## Публикация репозитория

```bash
git init -b main
git add .
git commit -m "Add Java calculator with GitHub Actions CI"
git remote add origin https://github.com/<username>/<repo>.git
git push -u origin main
```
