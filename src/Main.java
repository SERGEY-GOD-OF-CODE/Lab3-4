import exceptions.CarOccupiedException;
import exceptions.RoadVisibilityException;
import model.Car;
import model.City;
import model.Person;
import model.Road;
import model.Timer;
import records.Trousers;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();

        // персонажи
        Person vintik = new Person("Винтик", new Trousers("синие", false));
        Person shpuntik = new Person("Шпунтик", new Trousers("синие", false));
        Person shorty = new Person("коротышка", new Trousers("черные", true));

        // локи, случайное покрытие у дороги
        City flowerCity = new City("Цветочный город", 0, 500);
        City zmeevka = new City("Змеевка", 10, 300);

        String[] roadConditions = {"сухая и ровная", "слегка гравийная", "сильно пыльная", "сильный туман"};
        String chosenCondition = roadConditions[random.nextInt(roadConditions.length)];
        Road road = new Road("Дорога в Змеевку", 10, chosenCondition);

        // машине, прячем коротышку
        Car car = new Car("машинка", true);
        try {
            car.hideUnder(shorty);
        } catch (CarOccupiedException e) {
            System.out.println("[Событие] " + e.getMessage());
        }

        // осматриваемые объекты у дороги
        road.addObject(zmeevka);
        road.addObject(car);

        // начало
        Timer timer = new Timer();
        flowerCity.onEnter(vintik);
        flowerCity.onEnter(shpuntik);

        vintik.walk(road, timer);
        shpuntik.walk(road, timer);

        // задержка в пути, от -5 до 55, чтобы ловить ошибку
        int extraMinutes = random.nextInt(61) - 5;
        try {
            timer.passTime(extraMinutes);
        } catch (IllegalArgumentException e) {
            System.out.println("[Ошибка таймера] " + e.getMessage());
        }

        // сколько времени прошло
        if (timer.isLessThanHour()) {
            System.out.println("Не прошло и часа (прошло " + timer.getElapsedMinutes() + " мин.)...");
        } else {
            System.out.println("Прошло уже больше часа (" + timer.getElapsedMinutes() + " мин.)...");
        }

        // попытка разглядеть город
        try {
            road.checkVisibility();
            vintik.lookAt(zmeevka);
        } catch (RoadVisibilityException e) {
            System.out.println("Не удалось разглядеть город: " + e.getMessage());
        }

        // увидели автомобиль, подошли к нему
        System.out.println("Как раз в это время Винтик и Шпунтик увидели автомобиль.");
        vintik.approach(car);
        shpuntik.approach(car);

        // кто-то пытается с 50 процентным шансом залезть под машну, выдаст ошибку
        Person[] group = {vintik, shpuntik};
        try {
            if (random.nextInt(100) < 50) {
                car.hideUnder(group[random.nextInt(group.length)]);
            }
        } catch (CarOccupiedException e) {
            System.out.println("[Событие] " + group[random.nextInt(group.length)].getName() + " попытался спрятаться под машиной, но");
            System.out.println("[Событие] " + e.getMessage());
        }

        // осмотр машины + коротышки
        vintik.lookAt(car);
    }
}