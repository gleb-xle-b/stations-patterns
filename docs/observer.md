# Диаграмма классов: Observer (Наблюдатель)

Вариант 2, шаблон **Observer** на примере `StationRegistry` и `StationListener`.

```mermaid
classDiagram
    title Observer (Наблюдатель): реестр станций и подписчики

    class StationRegistry {
        <<Издатель / Subject>>
        -List~Station~ stations
        -List~StationListener~ listeners
        +subscribe(StationListener listener)
        +add(Station station)
        +getStations() List~Station~
    }

    class StationListener {
        <<Наблюдатель / Observer>>
        <<interface>>
        +stationAdded(Station station)
    }

    class Main {
        <<Подписчик / ConcreteObserver>>
        +main(String[] args)
    }

    class Station {
        <<Событие / Данные>>
        -String name
        -StationType type
        -int tracks
        +getName() String
        +getType() StationType
        +getTracks() int
    }

    StationRegistry o--> StationListener : оповещает подписчиков
    StationRegistry o--> Station : хранит
    StationListener <|.. Main : лямбда-подписка
```
