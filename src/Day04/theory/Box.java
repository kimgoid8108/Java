package Day04.theory;

public class Box<T> {
    private T value;

    public Box() {
    }

    T getValue() {
        return this.value;
    }
    void setValue(T newvalue) {
        this.value = newvalue;
    }
}
