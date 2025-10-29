/**
 * Автобус - може перевозити будь-яких пасажирів
 */
public class Bus extends Vehicle<Person> {
    public Bus(int maxSeats) {
        super(maxSeats);
    }
    
    @Override
    protected boolean canBoard(Person passenger) {
        return true; // Автобус може перевозити будь-яких пасажирів
    }
    
    @Override
    protected Person generateRandomPassenger() {
        String[] names = {"Олексій", "Марія", "Петро", "Анна", "Іван", "Оксана", "Сергій", "Наталія", "Андрій", "Тетяна"};
        String[] surnames = {"Петренко", "Іваненко", "Коваленко", "Сидоренко", "Коваль", "Мельник", "Шевченко", "Бондаренко", "Ткаченко", "Морозенко"};
        
        String name = names[(int)(Math.random() * names.length)] + " " + surnames[(int)(Math.random() * surnames.length)];
        
        int passengerType = (int)(Math.random() * 3);
        switch (passengerType) {
            case 0:
                return new RegularPassenger(name);
            case 1:
                String[] ranks = {"Рядовий", "Старший рядовий", "Сержант", "Старший сержант", "Лейтенант", "Старший лейтенант", "Капітан"};
                return new Firefighter(name, ranks[(int)(Math.random() * ranks.length)]);
            case 2:
                String badgeNumber = String.valueOf(10000 + (int)(Math.random() * 90000));
                return new PoliceOfficer(name, badgeNumber);
            default:
                return new RegularPassenger(name);
        }
    }
}
