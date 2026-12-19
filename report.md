# Лабораторная работа №10 (в шаблоне — №5): Шаблоны проектирования на готовом коде

**Выполнил:** Башлаков Г. Ю., группа ГИ-41, вариант 2.

## 1. Найденные шаблоны проектирования

### 1.1 Singleton (Одиночка) — `Config`

- **Классы:** `Config` (одиночка), `Main` (клиент).
- **Фрагмент кода:**
```java
private static Config instance;
private Config() { }
public static Config getInstance() {
    if (instance == null) { instance = new Config(); }
    return instance;
}
```
- **Признак:** закрытый конструктор `private Config()`, статическое поле `instance` и статический метод `getInstance()`, который всегда возвращает один и тот же экземпляр.
- **Зачем нужен:** хранит общие настройки программы (`divisionName`) в одном экземпляре, чтобы все части приложения использовали согласованные данные и не создавали лишние объекты.

### 1.2 Factory (Фабрика) — `StationFactory`

- **Классы:** `StationFactory` (фабрика), `Station` (продукт), `StationType` (тип продукта).
- **Фрагмент кода:**
```java
public static Station create(StationType type, String name) {
    switch (type) {
        case PASSENGER: return new Station(name, type, 4);
        case FREIGHT:   return new Station(name, type, 8);
        case SORTING:   return new Station(name, type, 20);
```
- **Признак:** статический метод `create(...)`, который по параметру `type` выбирает, какой объект `Station` создать.
- **Зачем нужен:** скрывает от вызывающего кода детали создания станции (в частности, число путей для каждого типа) и централизует создание объектов.

### 1.3 Observer (Наблюдатель) — `StationRegistry` и `StationListener`

- **Классы:** `StationRegistry` (издатель), `StationListener` (наблюдатель), лямбда-подписчик в `Main` (конкретный наблюдатель), `Station` (событие).
- **Фрагмент кода:**
```java
public void subscribe(StationListener listener) { listeners.add(listener); }
public void add(Station station) {
    stations.add(station);
    for (StationListener listener : listeners) { listener.stationAdded(station); }
}
```
- **Признак:** список подписчиков `listeners`, метод `subscribe(...)` и цикл оповещения вызовом `stationAdded(...)`.
- **Зачем нужен:** при добавлении новой станции автоматически уведомлять всех подписчиков (например, для вывода сообщения), не изменяя код реестра при добавлении новых получателей.

### 1.4 Strategy (Стратегия) — `TariffStrategy`

- **Классы:** `TariffStrategy` (стратегия), `StandardTariff` и `DiscountTariff` (конкретные стратегии), `TariffCalculator` (контекст).
- **Фрагмент кода:**
```java
public interface TariffStrategy { double cost(int wagons); }
public double calculate(int wagons) { return strategy.cost(wagons); }
calculator.setStrategy(new DiscountTariff());
```
- **Признак:** интерфейс с одним методом `cost(...)`, несколько его реализаций и контекст `TariffCalculator`, который хранит стратегию и делегирует ей расчёт.
- **Зачем нужен:** позволяет подменять способ расчёта стоимости (обычный или льготный тариф) без изменения класса `TariffCalculator`; новый тариф добавляется новым классом.

## 2. Диаграммы классов (вариант 2)

Для варианта 2 построены диаграммы классов для шаблонов **Singleton** и **Observer**:

- Singleton (Одиночка) — `docs/singleton.md`;
- Observer (Наблюдатель) — `docs/observer.md`.

На диаграммах подписаны роли участников: «Одиночка / Singleton», «Клиент», «Издатель / Subject», «Наблюдатель / Observer», «Подписчик / ConcreteObserver».

## 3. Улучшение кода (вариант 2)

В классе `StationDescriber` цепочка `if` заменена на набор описаний, выбираемых по типу станции через `EnumMap<StationType, String>`:

```java
private static final Map<StationType, String> DESCRIPTIONS = new EnumMap<>(StationType.class);
String description = DESCRIPTIONS.get(station.getType());
```

Теперь для каждого типа станции описание хранится в отображении, а метод `describe` не содержит ветвлений по типу. При неизвестном типе по-прежнему выбрасывается `IllegalArgumentException`. Существующие тесты `StationDescriberTest` проходят без изменений.

## 4. Расширение программы

Добавлен новый тип станции **`TECHNICAL`** с описанием «техническая станция, ремонт и осмотр составов»:

- константа `TECHNICAL` добавлена в перечисление `StationType`;
- описание типа добавлено в `DESCRIPTIONS` класса `StationDescriber`;
- в `StationFactory` для `TECHNICAL` задано создание станции с 6 путями;
- добавлен тест `TechnicalStationTest`, проверяющий описание и число путей новой станции.

Существующие форматы отчёта и поведение существующих типов станций не изменялись, все прежние тесты проходят.

## 5. Вывод

Замена цепочки `if` в `StationDescriber` на `Map<StationType, String>` сделала код более компактным и расширяемым: добавление нового типа станции требует лишь новой записи в перечислении и в отображении описаний, а не правки условий в методе `describe`. Шаблон Strategy в `TariffCalculator` аналогично отделяет выбор алгоритма от его использования и позволяет добавлять тарифы без изменения калькулятора. Шаблоны Singleton, Factory и Observer демонстрируют, как готовый код можно организовать вокруг ответственностей классов и взаимодействий между ними. При этом важно не усложнять код шаблонами там, где достаточно простого решения.
