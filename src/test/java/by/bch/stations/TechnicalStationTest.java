package by.bch.stations;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/** Проверка нового типа станции TECHNICAL (вариант 2). */
class TechnicalStationTest {
    @Test
    void technicalStationIsDescribed() {
        Station station = StationFactory.create(StationType.TECHNICAL, "Гомель-Технический");
        assertEquals("Гомель-Технический: техническая станция, ремонт и осмотр составов",
                new StationDescriber().describe(station));
        assertEquals(6, station.getTracks());
    }
}
