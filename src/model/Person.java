package model;

import enums.BodyPart;
import interfaces.Inspectable;
import records.Trousers;
import java.util.Objects;

public class Person {
    private final String name;
    private final Trousers trousers;

    public Person(String name, Trousers trousers) {
        this.name = name;
        this.trousers = trousers;
    }

    public void walk(Location loc, Timer timer) {
        loc.onEnter(this);
        if (timer != null) {
            timer.passTime(20);
        }
    }

    public void approach(Inspectable target) {
        System.out.println(name + " подошёл ближе к машине с названием " + target.getName() + ".");
    }

    public void lookAt(Inspectable target) {
        System.out.println(target.inspect());
    }

    public String describeUnderCar() {
        return "\n" + BodyPart.HEAD.getTitle() + " и " + BodyPart.CHEST.getTitle()
                + " его целиком скрывались под кузовом, наружу торчали только "
                + BodyPart.LEGS.getTitle() + ", на которых были " + trousers + ".";
    }

    public String getName() {
        return name;
    }

    public Trousers getTrousers() {
        return trousers;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person person)) return false;
        return Objects.equals(name, person.name) && Objects.equals(trousers, person.trousers);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, trousers);
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', trousers=" + trousers + "}";
    }
}