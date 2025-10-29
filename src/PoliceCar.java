/**
 * Поліцейська машина - може перевозити тільки поліцейських
 */
public class PoliceCar extends Car<PoliceOfficer> {
    public PoliceCar(int maxSeats) {
        super(maxSeats);
    }
    
    @Override
    protected PoliceOfficer generateRandomPassenger() {
        String[] names = {"Олексій", "Марія", "Петро", "Анна", "Іван", "Оксана", "Сергій", "Наталія", "Андрій", "Тетяна"};
        String[] surnames = {"Петренко", "Іваненко", "Коваленко", "Сидоренко", "Коваль", "Мельник", "Шевченко", "Бондаренко", "Ткаченко", "Морозенко"};
        
        String name = names[(int)(Math.random() * names.length)] + " " + surnames[(int)(Math.random() * surnames.length)];
        String badgeNumber = String.valueOf(10000 + (int)(Math.random() * 90000));
        
        return new PoliceOfficer(name, badgeNumber);
    }
    
    @Override
    protected boolean canBoard(PoliceOfficer passenger) {
        return true; // Поліцейська машина може перевозити тільки поліцейських
    }
}
