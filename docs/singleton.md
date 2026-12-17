# Диаграмма классов: Singleton (Одиночка)

Вариант 2, шаблон **Singleton** на примере класса `Config`.

```mermaid
classDiagram
    title Singleton (Одиночка): Config

    class Config {
        <<Одиночка / Singleton>>
        -static Config instance
        -String divisionName
        -Config()
        +static Config getInstance()
        +String getDivisionName()
    }

    class Client {
        <<Клиент>>
    }

    Client ..> Config : getInstance()
    note for Config "Закрытый конструктор и статический метод getInstance() возвращают единственный экземпляр"
```
