package model;

import exceptions.CarOccupiedException;
import interfaces.Inspectable;
import java.util.Objects;

public class Car implements Inspectable {
    private final String name;
    private final boolean isBroken;
    private Person hiddenPerson;

    public Car(String name, boolean isBroken) {
        this.name = name;
        this.isBroken = isBroken;
    }

    public void hideUnder(Person p) throws CarOccupiedException {
        if (this.hiddenPerson != null) {
            throw new CarOccupiedException(this.hiddenPerson.getName());
        }
        this.hiddenPerson = p;
    }

    @Override
    public String inspect() {
        String status = isBroken ? "сломанный автомобиль, стоявший посреди дороги" : "автомобиль на обочине";
        if (hiddenPerson != null) {
            return "Это " + status + ". Под машиной замечен " + hiddenPerson.getName() + ". "
                    + hiddenPerson.describeUnderCar();
        }
        return "Это " + status + ". Под машиной никого нет.";
    }

    @Override
    public String getName() {
        return name;
    }

    public boolean isBroken() {
        return isBroken;
    }

    public Person getHiddenPerson() {
        return hiddenPerson;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Car car)) return false;
        return isBroken == car.isBroken && Objects.equals(hiddenPerson, car.hiddenPerson);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isBroken, hiddenPerson);
    }

    @Override
    public String toString() {
        return "Car{isBroken=" + isBroken + ", hiddenPerson=" + hiddenPerson + "}";
    }
}