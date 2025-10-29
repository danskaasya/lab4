/**
 * Базовий клас для всіх транспортних засобів
 */
public abstract class Vehicle<T extends Person> {
    protected int maxSeats;
    protected java.util.List<T> passengers;
    
    public Vehicle(int maxSeats) {
        this.maxSeats = maxSeats;
        this.passengers = new java.util.ArrayList<>();
    }
    
    /**
     * Отримати максимальну кількість місць
     */
    public int getMaxSeats() {
        return maxSeats;
    }
    
    /**
     * Отримати кількість зайнятих місць
     */
    public int getOccupiedSeats() {
        return passengers.size();
    }
    
    /**
     * Перевірити чи можна посадити пасажира
     */
    protected abstract boolean canBoard(T passenger);
    
    /**
     * Посадити пасажира
     */
    public void boardPassenger(T passenger) throws Exception {
        if (passenger == null) {
            throw new IllegalArgumentException("Пасажир не може бути null");
        }
        
        if (!canBoard(passenger)) {
            throw new IllegalStateException("Цей тип пасажира не може бути посаджений в " + getClass().getSimpleName());
        }
        
        if (passengers.size() >= maxSeats) {
            throw new IllegalStateException("Всі місця зайняті");
        }
        
        passengers.add(passenger);
    }
    
    /**
     * Висадити пасажира
     */
    public void alightPassenger(T passenger) throws Exception {
        if (passenger == null) {
            throw new IllegalArgumentException("Пасажир не може бути null");
        }
        
        if (!passengers.contains(passenger)) {
            throw new IllegalStateException("Пасажир " + passenger.getName() + " не знаходиться в транспортному засобі");
        }
        
        passengers.remove(passenger);
    }
    
    /**
     * Отримати список пасажирів
     */
    public java.util.List<T> getPassengers() {
        return new java.util.ArrayList<>(passengers);
    }
    
    /**
     * Отримати загальну кількість людей (включаючи водія)
     */
    public int getTotalPeopleCount() {
        return passengers.size() + 1; // +1 для водія
    }
    
    /**
     * Автоматично заповнити транспортний засіб випадковими пасажирами
     */
    public void fillRandomly() throws Exception {
        // Очищаємо поточних пасажирів
        passengers.clear();
        
        // Генеруємо випадкову кількість пасажирів (від 1 до maxSeats)
        int passengerCount = (int) (Math.random() * maxSeats) + 1;
        
        for (int i = 0; i < passengerCount; i++) {
            T passenger = generateRandomPassenger();
            if (passenger != null && canBoard(passenger)) {
                passengers.add(passenger);
            }
        }
    }
    
    /**
     * Генерувати випадкового пасажира відповідного типу
     * Цей метод має бути перевизначений в підкласах
     */
    protected abstract T generateRandomPassenger();
    
    @Override
    public String toString() {
        return getClass().getSimpleName() + " (місць: " + maxSeats + ", зайнято: " + passengers.size() + ")";
    }
}
