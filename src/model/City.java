package model;

import java.util.Objects;

public class City extends Location {
    private final int population;

    public City(String name, int distance, int population) {
        super(name, distance);
        this.population = population;
    }

    @Override
    public void onEnter(Person p) {
        System.out.println(p.getName() + " находится в городе " + getName() + " (население: " + population + ").");
    }

    @Override
    public String inspect() {
        if (getDistance() > 0) {
            return "Вдали (примерно в " + getDistance() + " км) уже завиднелся город " + getName() + ".";
        }
        return "Город " + getName() + " с населением " + population + " коротышек.";
    }

    public int getPopulation() {
        return population;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City city)) return false;
        if (!super.equals(o)) return false;
        return population == city.population;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), population);
    }

    @Override
    public String toString() {
        return "City{name='" + getName() + "', distance=" + getDistance() + ", population=" + population + "}";
    }
}