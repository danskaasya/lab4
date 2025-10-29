/**
 * Базовий клас для автомобілів
 */
public abstract class Car<T extends Person> extends Vehicle<T> {
    public Car(int maxSeats) {
        super(maxSeats);
    }
}
