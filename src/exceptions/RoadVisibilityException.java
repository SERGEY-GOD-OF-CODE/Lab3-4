package exceptions;

public class RoadVisibilityException extends Exception {
    private final String surfaceCondition;

    public RoadVisibilityException(String surfaceCondition) {
        this.surfaceCondition = surfaceCondition;
    }

    @Override
    public String getMessage() {
        return "Плохая видимость на дороге из-за состояния покрытия: " + surfaceCondition;
    }
}