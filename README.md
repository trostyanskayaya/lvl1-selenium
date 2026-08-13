# e.trostyanskaya
# task3

## Задание 3 - Framework. Selenium WebDriver. Tools QA
Тестирование сайта [DemoQA](https://demoqa.com/)

## Технологии

- Java 21
- Maven 3.8+
- Selenium 4.46.0
- TestNG 7.10.2
- Jackson 2.17.1
- SLF4J + Logback

## Структура проекта
Проект состоит из двух Maven-модулей: **framework** и **tests**.

**framework** - фреймворк, не зависит от конкретного сайта:
- `core` - BrowserFactory, DriverSingleton
- `elements` - BaseElement, Button, Label, TextField, Attribute
- `pages` - BaseForm
- `models` - Config
- `utils` - AlertUtil, FileUtil, FrameUtil, JsUtil, JsonReader, JsReader, RandomUtil, StringsUtil, TableUtil, WindowUtil
- `resources/js` - JS-скрипты: click, get_element_text, scroll_into_view, scroll_to_end, wait_for_page_ready

**tests** - тесты и Page Object классы для demoqa:
- `pages` - AlertsPage, BrowserWindowsPage, FramesPage, LinksPage, MainPage, Menu, NestedFramesPage, RegistrationForm, SamplePage, UploadAndDownloadPage, WebTablesPage
- `models` - TestData
- `base` - TestBase
- `tests` - TestCase1, TestCase2, TestCase3, TestCase4, TestCase7
- `resources` - config.json, testdata.json, logback.xml


## Предварительные требования

Установите следующие инструменты:

**Java 21:**
```bash
java -version
```

**Maven 3.8+:**
```bash
mvn -version
```

**Google Chrome** или **Firefox** актуальной версии.

## Установка и запуск

**1. Клонировать репозиторий и перейти в ветку:**
```bash
git clone https://github.com/tquality-education-lvl1/e.trostyanskaya.git
git checkout task3
cd task3
```

**2. Собрать проект:**
```bash
mvn clean install -DskipTests
```

**3. Запустить все тесты в Chrome (по умолчанию):**
```bash
mvn test -pl demoqa
```

**4. Запустить тесты в Firefox:**
```bash
mvn test -pl demoqa -Dbrowser=firefox
```

**5. Запустить конкретный тест (например первый):**
```bash
mvn test -pl demoqa -Dtest=TestCase1
```

## Конфигурация

Файл `framework/src/main/resources/config.json`:

```json
{
  "browser": "chrome",
  "baseUrl": "https://demoqa.com/",
  "timeout": 10,
  "language": "en"
}
```

Браузер можно переопределить через системное свойство `-Dbrowser=firefox` без изменения файла.

## Тест-кейсы
Test case 1. Alerts (обязательный)

Test case 2. Iframe (обязательный)

Test case 3. Tables (обязательный)

Test case 4. Handles (обязательный)

Test case 7. Files. Uploading and downloading

## Результаты запуска

- **Логи:** `demoqa/logs/`
- **Скриншоты при падении:** `demoqa/screenshots/`
- **Скачанные файлы:** `demoqa/downloads/`