import java.util.ArrayList;
import java.util.List;

/**
 * Клас для представлення дороги з транспортними засобами
 */
public class Road {
    public List<Vehicle<? extends Person>> carsInRoad = new ArrayList<>();
    
    /**
     * Підрахувати загальну кількість людей, які перевозяться автомобілями на дорозі
     * @return загальна кількість людей (пасажири + водії)
     */
    public int getCountOfHumans() {
        int totalCount = 0;
        for (Vehicle<? extends Person> vehicle : carsInRoad) {
            totalCount += vehicle.getTotalPeopleCount();
        }
        return totalCount;
    }
    
    /**
     * Отримати детальну інформацію про кількість людей
     * @return рядок з детальною інформацією
     */
    public String getDetailedCount() {
        int totalDrivers = carsInRoad.size();
        int totalPassengers = 0;
        
        for (Vehicle<? extends Person> vehicle : carsInRoad) {
            totalPassengers += vehicle.getOccupiedSeats();
        }
        
        return String.format("Водії: %d, Пасажири: %d, Загалом: %d", 
                           totalDrivers, totalPassengers, totalDrivers + totalPassengers);
    }
    
    /**
     * Додати автомобіль на дорогу
     * @param vehicle транспортний засіб для додавання
     */
    public void addCarToRoad(Vehicle<? extends Person> vehicle) {
        if (vehicle == null) {
            throw new IllegalArgumentException("Транспортний засіб не може бути null");
        }
        carsInRoad.add(vehicle);
    }
    
    /**
     * Видалити автомобіль з дороги
     * @param vehicle транспортний засіб для видалення
     */
    public void removeCarFromRoad(Vehicle<? extends Person> vehicle) {
        if (vehicle == null) {
            throw new IllegalArgumentException("Транспортний засіб не може бути null");
        }
        carsInRoad.remove(vehicle);
    }
    
    /**
     * Отримати список всіх транспортних засобів на дорозі
     * @return список транспортних засобів
     */
    public List<Vehicle<? extends Person>> getCarsInRoad() {
        return new ArrayList<>(carsInRoad);
    }
    
    /**
     * Очистити дорогу від всіх транспортних засобів
     */
    public void clearRoad() {
        carsInRoad.clear();
    }
    
    /**
     * Отримати кількість транспортних засобів на дорозі
     * @return кількість транспортних засобів
     */
    public int getVehicleCount() {
        return carsInRoad.size();
    }
    
    @Override
    public String toString() {
        return "Road{vehicles=" + carsInRoad.size() + ", totalPeople=" + getCountOfHumans() + "}";
    }
}
