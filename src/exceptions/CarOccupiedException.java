package exceptions;

public class CarOccupiedException extends Exception {
    private final String personName;

    public CarOccupiedException(String personName) {
        this.personName = personName;
    }

    @Override
    public String getMessage() {
        return "Место под машиной уже занято! Там прячется " + personName;
    }
}