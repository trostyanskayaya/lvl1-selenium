# Task 2: Автоматизация UI-тестирования Steam

## Что сделано

**Тест-кейс 1: Проверка раздела About**
- Реализован переход на страницу About и валидация статистики игроков.
- Добавлена логическая проверка: количество игроков "в игре" меньше количества "онлайн".
- Проверен корректный возврат на главную страницу магазина (Store) после просмотра статистики.

**Тест-кейс 2: Фильтрация и проверка данных в "Лидерах продаж"**
- Реализован переход в раздел Top Sellers и открытие полного списка лидеров продаж.
- Автоматизировано применение цепочки фильтров.
- Реализована обработка загрузки страницы через скроллинг.
- Добавлена валидация соответствия заявленного количества результатов реальному числу игр.
- Реализована проверка соответствия данных на страницах.


## Файлы

- `test/tests/TestCase1.java` - сценарий проверки статистики раздела About.
- `test/java/tests/TestCase2.java` - сценарий фильтрации Top Sellers и сверки данных.
- `java/pages/` - классы Page Object (`TopSellersPage`, `FirstGamePage`, `AboutPage`, `BasePage`, `HeaderPage`, `Home{age`, `StorePage`, `TopSellersPage`).
- `java/models/` - бизнес-объект `GameData` и классы `TestData`, `Config`, `TestCase1Data`, `TestCase2Data`
- `test/resources/testData.json` - внешний файл с конфигурацией фильтров, локаторов и ожидаемых значений.
- `java/core/` - `BrowserFactory`, `DriverSingleton`.
- `java/utils/` - `JsonReader`.
- `test/java/base/` - абстрактный класс `TestBase`
- `java/resources/config.json`

## Как проверить

1. Перейти в директорию проекта:
     ```bash                                                                                                                                        
     cd task2                                                                                                                                       
                                                                                                                                                    
2. Загрузить зависимости:  
    ```bash
   mvn dependency:resolve
3. Запустить все тесты:                                                                                                                           
   ```bash
    mvn test
4. Запустить конкретный тест:  
    ```bash
   mvn test -Dtest=TestCase1                                                                                                                         
   mvn test -Dtest=TestCase2 