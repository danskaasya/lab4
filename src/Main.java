/**
 * Головний клас для демонстрації роботи транспортної системи
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Демонстрація транспортної системи ===\n");
        
        // Запуск модульних тестів
        VehicleTests.main(args);
        
        System.out.println("\n=== Демонстрація роботи з дорогою ===");
        demonstrateRoadUsage();
    }
    
    /**
     * Демонстрація використання класу Road
     */
    public static void demonstrateRoadUsage() {
        Road road = new Road();
        
        // Створюємо різні транспортні засоби
        Bus cityBus = new Bus(50);
        Taxi yellowTaxi = new Taxi(4);
        FireTruck emergencyTruck = new FireTruck(6);
        PoliceCar patrolCar = new PoliceCar(4);
        
        // Додаємо їх на дорогу
        road.addCarToRoad(cityBus);
        road.addCarToRoad(yellowTaxi);
        road.addCarToRoad(emergencyTruck);
        road.addCarToRoad(patrolCar);
        
        System.out.println("На дорозі знаходиться " + road.getVehicleCount() + " транспортних засобів");
        System.out.println("Загальна кількість людей (водії): " + road.getCountOfHumans());
        
        // Посаджуємо пасажирів автоматично
        try {
            System.out.println("Автоматично заповнюємо транспортні засоби випадковими пасажирами...");
            
            cityBus.fillRandomly();
            yellowTaxi.fillRandomly();
            emergencyTruck.fillRandomly();
            patrolCar.fillRandomly();
            
            System.out.println("✓ Всі транспортні засоби заповнено випадковими пасажирами");
            
        } catch (Exception e) {
            System.out.println("Помилка при автоматичному заповненні: " + e.getMessage());
        }
        
        // Посаджуємо пасажирів вручну (для демонстрації)
        try {
            // Автобус - будь-які пасажири
            cityBus.boardPassenger(new RegularPassenger("Марія Коваленко"));
            cityBus.boardPassenger(new Firefighter("Олександр Вогнебор", "Старший лейтенант"));
            cityBus.boardPassenger(new PoliceOfficer("Ірина Правоохорон", "54321"));
            
            // Таксі - будь-які пасажири
            yellowTaxi.boardPassenger(new RegularPassenger("Петро Іваненко"));
            yellowTaxi.boardPassenger(new RegularPassenger("Оксана Петренко"));
            
            // Пожежна машина - тільки пожежники
            emergencyTruck.boardPassenger(new Firefighter("Сергій Рятувальник", "Капітан"));
            emergencyTruck.boardPassenger(new Firefighter("Андрій Вогнегасник", "Лейтенант"));
            
            // Поліцейська машина - тільки поліцейські
            patrolCar.boardPassenger(new PoliceOfficer("Володимир Охоронець", "98765"));
            
            System.out.println("\nПісля посадки пасажирів:");
            System.out.println("Загальна кількість людей на дорозі: " + road.getCountOfHumans());
            
            // Показуємо деталі по кожному транспортному засобу
            System.out.println("\nДеталі транспортних засобів:");
            System.out.println("Автобус: " + cityBus.getOccupiedSeats() + "/" + cityBus.getMaxSeats() + " місць");
            System.out.println("Таксі: " + yellowTaxi.getOccupiedSeats() + "/" + yellowTaxi.getMaxSeats() + " місць");
            System.out.println("Пожежна машина: " + emergencyTruck.getOccupiedSeats() + "/" + emergencyTruck.getMaxSeats() + " місць");
            System.out.println("Поліцейська машина: " + patrolCar.getOccupiedSeats() + "/" + patrolCar.getMaxSeats() + " місць");
            
        } catch (Exception e) {
            System.out.println("Помилка при посадці пасажирів: " + e.getMessage());
        }
        
        System.out.println("\n" + road);
    }
}
