import exceptions.CarOccupiedException;
import exceptions.RoadVisibilityException;
import model.Car;
import model.City;
import model.Person;
import model.Road;
import model.Timer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import records.Trousers;

import static org.junit.jupiter.api.Assertions.*;

public class LabTests {

    private Person vintik;
    private Person shpuntik;
    private Car car;
    private Timer timer;

    @BeforeEach
    void setUp() {
        // Выполняется перед КАЖДЫМ тестом, чтобы тесты не влияли друг на друга
        vintik = new Person("Винтик", new Trousers("синие", true));
        shpuntik = new Person("Шпунтик", new Trousers("зелёные", false));
        car = new Car("Победа", true);
        timer = new Timer();
    }

    // --- Тесты для Car ---

    @Test
    void testHideUnderCarSuccess() throws CarOccupiedException {
        car.hideUnder(vintik);
        assertEquals(vintik, car.getHiddenPerson());
    }

    @Test
    void testHideUnderCarThrowsWhenOccupied() throws CarOccupiedException {
        car.hideUnder(vintik);

        CarOccupiedException ex = assertThrows(
                CarOccupiedException.class,
                () -> car.hideUnder(shpuntik)
        );
        assertTrue(ex.getMessage().contains("Винтик"));
    }

    @Test
    void testCarInspectChangesWhenPersonHides() throws CarOccupiedException {
        assertTrue(car.inspect().contains("Под машиной никого нет"));

        car.hideUnder(vintik);
        String result = car.inspect();

        assertTrue(result.contains("Винтик"));
        assertTrue(result.contains("голова"));
    }

    // --- Тесты для Timer ---

    @Test
    void testTimerBoundaryValues() {
        timer.passTime(59);
        assertEquals(59, timer.getElapsedMinutes());
        assertTrue(timer.isLessThanHour());

        timer.passTime(1);
        assertEquals(60, timer.getElapsedMinutes());
        assertFalse(timer.isLessThanHour());
    }

    @Test
    void testTimerNegativeTimeThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> timer.passTime(-10));
    }

    // --- Тесты для Road и City (Location) ---

    @Test
    void testRoadVisibilityThrowsOnDustOrFog() {
        Road dustyRoad = new Road("Шоссе", 5, "пыльная дорога");
        Road foggyRoad = new Road("Тракт", 3, "густой туман");

        assertThrows(RoadVisibilityException.class, dustyRoad::checkVisibility);
        assertThrows(RoadVisibilityException.class, foggyRoad::checkVisibility);
    }

    @Test
    void testRoadVisibilityClearDoesNotThrow() {
        Road cleanRoad = new Road("Шоссе", 5, "чистый асфальт");
        assertDoesNotThrow(cleanRoad::checkVisibility);
    }

    @Test
    void testCityInspectAndAddObject() {
        City farCity = new City("Зелёный город", 10, 500);
        City nearCity = new City("Цветочный город", 0, 300);

        assertTrue(farCity.inspect().contains("10 км"));
        assertTrue(nearCity.inspect().contains("300 коротышек"));

        farCity.addObject(car);
        assertEquals(1, farCity.getObjects().size());
        assertEquals(car, farCity.getObjects().get(0));
    }

    // --- Тесты для Person ---

    @Test
    void testPersonWalkAdvancesTimer() {
        City city = new City("Цветочный город", 0, 300);
        vintik.walk(city, timer);

        assertEquals(20, timer.getElapsedMinutes());
    }

    @Test
    void testPersonEqualsAndHashCode() {
        Person vintikCopy = new Person("Винтик", new Trousers("синие", true));

        assertEquals(vintik, vintikCopy);
        assertEquals(vintik.hashCode(), vintikCopy.hashCode());
        assertNotEquals(vintik, shpuntik);
    }
}