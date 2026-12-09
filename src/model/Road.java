package model;

import exceptions.RoadVisibilityException;
import java.util.Objects;

public class Road extends Location {
    private final String surfaceCondition;

    public Road(String name, int distance, String surfaceCondition) {
        super(name, distance);
        this.surfaceCondition = surfaceCondition;
    }

    @Override
    public void onEnter(Person p) {
        System.out.println(p.getName() + " вышел из города и зашагал по дороге (" + surfaceCondition + ").");
    }

    public void checkVisibility() throws RoadVisibilityException {
        if (surfaceCondition.toLowerCase().contains("пыл") || surfaceCondition.toLowerCase().contains("туман")) {
            throw new RoadVisibilityException(surfaceCondition);
        }
    }

    @Override
    public String inspect() {
        return "Дорога «" + getName() + "», покрытие: " + surfaceCondition + ".";
    }

    public String getSurfaceCondition() {
        return surfaceCondition;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Road road)) return false;
        if (!super.equals(o)) return false;
        return Objects.equals(surfaceCondition, road.surfaceCondition);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), surfaceCondition);
    }

    @Override
    public String toString() {
        return "Road{name='" + getName() + "', surfaceCondition='" + surfaceCondition + "'}";
    }
}