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
- `elements` - BaseElement, Button, Label, TextField, Attribute, Calendar, ProgressBar, Slider
- `pages` - BaseForm
- `models` - Config
- `utils` - AlertUtil, FileUtil, FrameUtil, JsUtil, JsonReader, JsReader, RandomUtil, TableUtil, WindowUtil, PathUtil, WaitUtil, DateUtil, StringUtil
- `resources/js` - JS-скрипты: click, get_body_text, scroll_into_view, wait_for_page_ready

**tests** - тесты и Page Object классы для demoqa:
- `pages` - AlertsPage, BrowserWindowsPage, FramesPage, LinksPage, MainPage, Menu, NestedFramesPage, RegistrationForm, SamplePage, UploadAndDownloadPage, WebTablesPage, DatePickerPage, ProgressBarPage, SliderPage
- `models` - TestData
- `base` - TestBase
- `tests` - AlertsTest, DatePickerTest, FilesTest, HandlesTest, IframeTest, SliderProgressBarTest, WebTablesTest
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
mvn test -pl tests 
```

**4. Запустить тесты в Firefox:**
```bash
mvn test -pl tests -Dbrowser=firefox
```

**5. Запустить конкретный тест (например AlertsTest):**
```bash
mvn test -pl tests -Dtest=AlertsTest
```

## Конфигурация

Файл `tests/src/main/resources/config.json`:

```json
{
  "baseUrl": "https://demoqa.com/",
  "browser": "chrome",
  "timeout": 3,
  "pollingMs": 10,
  "downloadTimeout": 30,
  "pageLoadTimeout": 15,
  "language": "en",
  "chromeArguments": [
    "--disable-search-engine-choice-screen",
    "--accept-lang=en"
  ],
  "firefoxArguments": [
    "-private"
  ],
  "firefoxPreferences": {
    "intl.accept_languages": "en",
    "browser.download.folderList": "2",
    "browser.download.dir": "downloads",
    "browser.helperApps.neverAsk.saveToDisk": "application/octet-stream,image/jpeg"
  },
  "chromePreferences": {
    "download.default_directory": "downloads"
  }
}
```

Браузер можно переопределить через системное свойство `-Dbrowser=firefox` без изменения файла.

## Тест-кейсы
Test case 1. AlertsTest (обязательный)

Test case 2. IframeTest (обязательный)

Test case 3. WebTablesTest (обязательный)

Test case 4. HandlesTest (обязательный)

Test case 5. SliderProgressBarTest

Test case 6. DatePickerTest

Test case 7. FilesTest. Uploading and downloading

## Результаты запуска

- **Логи:** `tests/logs/`
- **Скриншоты при падении:** `tests/screenshots/`
- **Скачанные файлы:** `tests/downloads/`