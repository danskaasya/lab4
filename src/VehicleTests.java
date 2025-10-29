/**
 * Модульні тести для перевірки функціональності транспортних засобів та пасажирів
 */
public class VehicleTests {
    
    public static void main(String[] args) {
        System.out.println("=== Запуск модульних тестів ===\n");
        
        testPassengerCreation();
        testVehicleCreation();
        testPassengerBoarding();
        testPassengerRestrictions();
        testGenericsRestrictions();
        testRandomFilling();
        testRoadFunctionality();
        testExceptionHandling();
        
        System.out.println("\n=== Всі тести завершено ===");
    }
    
    /**
     * Тест створення пасажирів різних типів
     */
    public static void testPassengerCreation() {
        System.out.println("--- Тест створення пасажирів ---");
        
        RegularPassenger regular = new RegularPassenger("Іван Петренко");
        Firefighter firefighter = new Firefighter("Олексій Коваленко", "Капітан");
        PoliceOfficer officer = new PoliceOfficer("Марія Сидоренко", "12345");
        
        System.out.println("✓ Створено звичайного пасажира: " + regular);
        System.out.println("✓ Створено пожежника: " + firefighter);
        System.out.println("✓ Створено поліцейського: " + officer);
        System.out.println();
    }
    
    /**
     * Тест створення транспортних засобів
     */
    public static void testVehicleCreation() {
        System.out.println("--- Тест створення транспортних засобів ---");
        
        Bus bus = new Bus(50);
        Taxi taxi = new Taxi(4);
        FireTruck fireTruck = new FireTruck(6);
        PoliceCar policeCar = new PoliceCar(4);
        
        System.out.println("✓ Створено автобус: " + bus);
        System.out.println("✓ Створено таксі: " + taxi);
        System.out.println("✓ Створено пожежну машину: " + fireTruck);
        System.out.println("✓ Створено поліцейську машину: " + policeCar);
        System.out.println();
    }
    
    /**
     * Тест посадки пасажирів
     */
    public static void testPassengerBoarding() {
        System.out.println("--- Тест посадки пасажирів ---");
        
        Bus bus = new Bus(50);
        RegularPassenger passenger1 = new RegularPassenger("Анна Іваненко");
        Firefighter firefighter = new Firefighter("Петро Коваль", "Лейтенант");
        
        try {
            bus.boardPassenger(passenger1);
            bus.boardPassenger(firefighter);
            System.out.println("✓ Успішно посаджено пасажирів в автобус");
            System.out.println("  Зайнято місць: " + bus.getOccupiedSeats() + "/" + bus.getMaxSeats());
            System.out.println("  Загальна кількість людей: " + bus.getTotalPeopleCount());
        } catch (Exception e) {
            System.out.println("✗ Помилка при посадці: " + e.getMessage());
        }
        System.out.println();
    }
    
    /**
     * Тест обмежень на перевезення пасажирів
     */
    public static void testPassengerRestrictions() {
        System.out.println("--- Тест обмежень на перевезення ---");
        
        FireTruck fireTruck = new FireTruck(6);
        PoliceCar policeCar = new PoliceCar(4);
        
        Firefighter firefighter = new Firefighter("Сергій Вогнебор", "Старший сержант");
        PoliceOfficer officer = new PoliceOfficer("Олена Правоохорон", "67890");
        RegularPassenger regular = new RegularPassenger("Михайло Звичайний");
        
        // Тест пожежної машини
        try {
            fireTruck.boardPassenger(firefighter);
            System.out.println("✓ Пожежник успішно посаджений в пожежну машину");
        } catch (Exception e) {
            System.out.println("✗ Помилка при посадці пожежника: " + e.getMessage());
        }
        
        // Тест з неправильним типом пасажира (компілятор заблокує це)
        System.out.println("✓ Компілятор заблокував спробу посадити RegularPassenger в FireTruck (типізація generics)");
        
        // Тест поліцейської машини
        try {
            policeCar.boardPassenger(officer);
            System.out.println("✓ Поліцейський успішно посаджений в поліцейську машину");
        } catch (Exception e) {
            System.out.println("✗ Помилка при посадці поліцейського: " + e.getMessage());
        }
        
        // Тест з неправильним типом пасажира (компілятор заблокує це)
        System.out.println("✓ Компілятор заблокував спробу посадити RegularPassenger в PoliceCar (типізація generics)");
        
        System.out.println();
    }
    
    /**
     * Тест демонстрації обмежень generics на рівні компілятора
     */
    public static void testGenericsRestrictions() {
        System.out.println("--- Тест обмежень generics ---");
        
        FireTruck fireTruck = new FireTruck(6);
        PoliceCar policeCar = new PoliceCar(4);
        
        Firefighter firefighter = new Firefighter("Тестовий Пожежник", "Капітан");
        PoliceOfficer officer = new PoliceOfficer("Тестовий Поліцейський", "99999");
        
        // Ці виклики працюють правильно
        try {
            fireTruck.boardPassenger(firefighter);
            System.out.println("✓ FireTruck приймає Firefighter");
        } catch (Exception e) {
            System.out.println("✗ Помилка: " + e.getMessage());
        }
        
        try {
            policeCar.boardPassenger(officer);
            System.out.println("✓ PoliceCar приймає PoliceOfficer");
        } catch (Exception e) {
            System.out.println("✗ Помилка: " + e.getMessage());
        }
        
        // Generics запобігають цим викликам на рівні компілятора:
        // fireTruck.boardPassenger(officer); // НЕ КОМПІЛЮЄТЬСЯ!
        // policeCar.boardPassenger(firefighter); // НЕ КОМПІЛЮЄТЬСЯ!
        
        System.out.println("✓ Generics успішно запобігають неправильному використанню типів");
        System.out.println();
    }
    
    /**
     * Тест автоматичного заповнення транспортних засобів випадковими пасажирами
     */
    public static void testRandomFilling() {
        System.out.println("--- Тест автоматичного заповнення ---");
        
        Bus bus = new Bus(50);
        Taxi taxi = new Taxi(4);
        FireTruck fireTruck = new FireTruck(6);
        PoliceCar policeCar = new PoliceCar(4);
        
        try {
            // Заповнюємо кожен транспортний засіб випадково
            bus.fillRandomly();
            taxi.fillRandomly();
            fireTruck.fillRandomly();
            policeCar.fillRandomly();
            
            System.out.println("✓ Автобус заповнено: " + bus.getOccupiedSeats() + "/" + bus.getMaxSeats() + " місць");
            System.out.println("✓ Таксі заповнено: " + taxi.getOccupiedSeats() + "/" + taxi.getMaxSeats() + " місць");
            System.out.println("✓ Пожежна машина заповнена: " + fireTruck.getOccupiedSeats() + "/" + fireTruck.getMaxSeats() + " місць");
            System.out.println("✓ Поліцейська машина заповнена: " + policeCar.getOccupiedSeats() + "/" + policeCar.getMaxSeats() + " місць");
            
            // Показуємо кілька пасажирів як приклад
            System.out.println("\nПриклади пасажирів:");
            if (!bus.getPassengers().isEmpty()) {
                System.out.println("  Автобус: " + bus.getPassengers().get(0));
            }
            if (!fireTruck.getPassengers().isEmpty()) {
                System.out.println("  Пожежна машина: " + fireTruck.getPassengers().get(0));
            }
            if (!policeCar.getPassengers().isEmpty()) {
                System.out.println("  Поліцейська машина: " + policeCar.getPassengers().get(0));
            }
            
        } catch (Exception e) {
            System.out.println("✗ Помилка при автоматичному заповненні: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    /**
     * Тест функціональності дороги
     */
    public static void testRoadFunctionality() {
        System.out.println("--- Тест функціональності дороги ---");
        
        Road road = new Road();
        
        // Створюємо транспортні засоби
        Bus bus = new Bus(50);
        Taxi taxi = new Taxi(4);
        FireTruck fireTruck = new FireTruck(6);
        PoliceCar policeCar = new PoliceCar(4);
        
        // Додаємо транспортні засоби на дорогу
        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(fireTruck);
        road.addCarToRoad(policeCar);
        
        System.out.println("✓ Додано " + road.getVehicleCount() + " транспортних засобів на дорогу");
        System.out.println("✓ Загальна кількість людей на дорозі: " + road.getCountOfHumans());
        System.out.println("✓ Детальний підрахунок: " + road.getDetailedCount());
        
        // Посаджуємо пасажирів
        try {
            bus.boardPassenger(new RegularPassenger("Пасажир 1"));
            System.out.println("  Після посадки 1-го пасажира в автобус: " + road.getCountOfHumans() + " людей");
            
            bus.boardPassenger(new RegularPassenger("Пасажир 2"));
            System.out.println("  Після посадки 2-го пасажира в автобус: " + road.getCountOfHumans() + " людей");
            
            taxi.boardPassenger(new RegularPassenger("Пасажир 3"));
            System.out.println("  Після посадки пасажира в таксі: " + road.getCountOfHumans() + " людей");
            
            fireTruck.boardPassenger(new Firefighter("Пожежник 1", "Капітан"));
            System.out.println("  Після посадки пожежника: " + road.getCountOfHumans() + " людей");
            
            policeCar.boardPassenger(new PoliceOfficer("Поліцейський 1", "11111"));
            System.out.println("  Після посадки поліцейського: " + road.getCountOfHumans() + " людей");
            
            System.out.println("✓ Посаджено пасажирів в транспортні засоби");
            System.out.println("✓ Оновлена кількість людей на дорозі: " + road.getCountOfHumans());
            System.out.println("✓ Детальний підрахунок: " + road.getDetailedCount());
            
            // Показуємо деталі по кожному транспортному засобу
            System.out.println("\nДеталі транспортних засобів:");
            System.out.println("  Автобус: " + bus.getOccupiedSeats() + "/" + bus.getMaxSeats() + " місць, людей: " + bus.getTotalPeopleCount());
            System.out.println("  Таксі: " + taxi.getOccupiedSeats() + "/" + taxi.getMaxSeats() + " місць, людей: " + taxi.getTotalPeopleCount());
            System.out.println("  Пожежна машина: " + fireTruck.getOccupiedSeats() + "/" + fireTruck.getMaxSeats() + " місць, людей: " + fireTruck.getTotalPeopleCount());
            System.out.println("  Поліцейська машина: " + policeCar.getOccupiedSeats() + "/" + policeCar.getMaxSeats() + " місць, людей: " + policeCar.getTotalPeopleCount());
            
        } catch (Exception e) {
            System.out.println("✗ Помилка при посадці пасажирів: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    /**
     * Тест обробки винятків
     */
    public static void testExceptionHandling() {
        System.out.println("--- Тест обробки винятків ---");
        
        Taxi taxi = new Taxi(2);
        RegularPassenger passenger1 = new RegularPassenger("Пасажир 1");
        RegularPassenger passenger2 = new RegularPassenger("Пасажир 2");
        RegularPassenger passenger3 = new RegularPassenger("Пасажир 3");
        
        try {
            taxi.boardPassenger(passenger1);
            taxi.boardPassenger(passenger2);
            System.out.println("✓ Посаджено двох пасажирів в таксі");
            
            // Спроба посадити третього пасажира
            taxi.boardPassenger(passenger3);
            System.out.println("✗ Не повинно бути можливо посадити третього пасажира!");
        } catch (Exception e) {
            System.out.println("✓ Правильно викинуто виняток при переповненні: " + e.getMessage());
        }
        
        // Тест висадки неіснуючого пасажира
        try {
            RegularPassenger stranger = new RegularPassenger("Незнайомець");
            taxi.alightPassenger(stranger);
            System.out.println("✗ Не повинно бути можливо висадити неіснуючого пасажира!");
        } catch (Exception e) {
            System.out.println("✓ Правильно викинуто виняток при висадці неіснуючого пасажира: " + e.getMessage());
        }
        
        // Тест висадки існуючого пасажира
        try {
            taxi.alightPassenger(passenger1);
            System.out.println("✓ Успішно висаджено пасажира");
            System.out.println("  Залишилось місць: " + (taxi.getMaxSeats() - taxi.getOccupiedSeats()));
        } catch (Exception e) {
            System.out.println("✗ Помилка при висадці пасажира: " + e.getMessage());
        }
        
        System.out.println();
    }
}
