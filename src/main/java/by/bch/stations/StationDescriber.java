package by.bch.stations;

import java.util.EnumMap;
import java.util.Map;

/** Выдаёт короткое описание станции. */
public class StationDescriber {

    // Вариант 2: описания выбираются по типу станции через Map, без цепочки if.
    private static final Map<StationType, String> DESCRIPTIONS = new EnumMap<>(StationType.class);

    static {
        DESCRIPTIONS.put(StationType.PASSENGER, "пассажирская станция, посадка и высадка");
        DESCRIPTIONS.put(StationType.FREIGHT, "грузовая станция, погрузка и выгрузка");
        DESCRIPTIONS.put(StationType.SORTING, "сортировочная станция, формирование составов");
        DESCRIPTIONS.put(StationType.TECHNICAL, "техническая станция, ремонт и осмотр составов");
    }

    public String describe(Station station) {
        String description = DESCRIPTIONS.get(station.getType());
        if (description == null) {
            throw new IllegalArgumentException("Неизвестный тип");
        }
        return station.getName() + ": " + description;
    }
}
