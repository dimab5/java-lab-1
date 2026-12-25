# java-lab-1

Консольный калькулятор на Java 17. Для сборки нужен Maven.

## Сборка и тесты

```sh
mvn --batch-mode --no-transfer-progress verify
```

JUnit проверяет последовательные вычисления, деление на ноль, неизвестную операцию и сброс результата.
После успешной сборки JAR находится в `target/calculator-1.0-SNAPSHOT.jar`.

В [GitHub Actions](https://github.com/dimab5/java-lab-1/actions/workflows/ci-cd.yml) откройте успешный запуск CI и выберите **calculator-jar** в разделе **Artifacts**.

## Docker

Для локальной сборки и запуска из корня проекта нужны Docker и режим Linux-контейнеров.

```sh
docker build -t java-lab-1:local .
docker run --rm -it java-lab-1:local
```

На этапе build Maven собирает и тестирует приложение. В runtime переносится только JAR. Калькулятор запускается на Java 17 JRE от непривилегированного пользователя.

### Образ из GitHub Container Registry

После успешной проверки push в main задание publish собирает и отправляет образ в GHCR за один шаг. Тег состоит из префикса `sha-` и полного SHA коммита. Затем CI скачивает образ и проверяет результат умножения. Для pull request выполняется только задание build.

Для закрытого пакета нужен доступ на чтение. Перед скачиванием выполните `docker login ghcr.io -u ВАШ_ЛОГИН` и введите в запросе пароля персональный токен GitHub (classic) с правом `read:packages`.

В PowerShell из каталога проекта на коммите успешной публикации выполните

```powershell
$image = "ghcr.io/dimab5/java-lab-1:sha-$(git rev-parse HEAD)"
docker pull $image
docker run --rm -it $image
```

Введите по очереди `6`, `*`, `7`, нажимая Enter после каждого значения. Калькулятор выведет `Result: 42.0`. Команда `C` сбрасывает результат, `S` завершает работу. Для проверки одной командой в PowerShell используйте

```powershell
'6 * 7 S' | docker run --rm -i $image
```
