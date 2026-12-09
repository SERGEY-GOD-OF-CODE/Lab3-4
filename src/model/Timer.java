package model;

import java.util.Objects;

public class Timer {
    private int elapsedMinutes;

    public Timer() {
        this.elapsedMinutes = 0;
    }

    public void passTime(int minutes) {
        if (minutes < 0) {
            throw new IllegalArgumentException("Время не может быть отрицательным: " + minutes);
        }
        this.elapsedMinutes += minutes;
    }

    public boolean isLessThanHour() {
        return elapsedMinutes < 60;
    }

    public int getElapsedMinutes() {
        return elapsedMinutes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Timer timer)) return false;
        return elapsedMinutes == timer.elapsedMinutes;
    }

    @Override
    public int hashCode() {
        return Objects.hash(elapsedMinutes);
    }

    @Override
    public String toString() {
        return "Timer{elapsedMinutes=" + elapsedMinutes + "}";
    }
}