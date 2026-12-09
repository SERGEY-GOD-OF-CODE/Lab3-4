package model;

import interfaces.Inspectable;
import java.util.ArrayList;
import java.util.Objects;

public abstract class Location implements Inspectable {
    private final String name;
    private final int distance;
    private final ArrayList<Inspectable> objects;

    public Location(String name, int distance) {
        this.name = name;
        this.distance = distance;
        this.objects = new ArrayList<>();
    }

    public abstract void onEnter(Person p);

    public void addObject(Inspectable obj) {
        objects.add(obj);
    }

    public String getName() {
        return name;
    }

    public int getDistance() {
        return distance;
    }

    public ArrayList<Inspectable> getObjects() {
        return objects;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Location location)) return false;
        return distance == location.distance &&
                Objects.equals(name, location.name) &&
                Objects.equals(objects, location.objects);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, distance, objects);
    }

    @Override
    public String toString() {
        return "Location{name='" + name + "', distance=" + distance + "}";
    }
}