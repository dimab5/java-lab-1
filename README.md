# java-lab-1

Консольный калькулятор на Java 17. Для сборки нужен Maven.

## Сборка и тесты

```sh
mvn --batch-mode --no-transfer-progress verify
```

JUnit проверяет последовательные вычисления, деление на ноль, неизвестную операцию и сброс результата.
После успешной сборки JAR находится в `target/calculator-1.0-SNAPSHOT.jar`.

В [GitHub Actions](https://github.com/dimab5/java-lab-1/actions/workflows/ci-cd.yml) откройте успешный запуск CI и выберите **calculator-jar** в разделе **Artifacts**.
