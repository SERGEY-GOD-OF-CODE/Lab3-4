package records;

public record Trousers(String color, boolean isDirty) {
    // в зависимости от поля засаленные или чистые
    @Override public String toString() {
        return color + (isDirty ? " засаленные" : " чистые") + " брюки";
    }
}