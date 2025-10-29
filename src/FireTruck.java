/**
 * Пожежна машина - може перевозити тільки пожежників
 */
public class FireTruck extends Car<Firefighter> {
    public FireTruck(int maxSeats) {
        super(maxSeats);
    }
    
    @Override
    protected Firefighter generateRandomPassenger() {
        String[] names = {"Олексій", "Марія", "Петро", "Анна", "Іван", "Оксана", "Сергій", "Наталія", "Андрій", "Тетяна"};
        String[] surnames = {"Петренко", "Іваненко", "Коваленко", "Сидоренко", "Коваль", "Мельник", "Шевченко", "Бондаренко", "Ткаченко", "Морозенко"};
        String[] ranks = {"Рядовий", "Старший рядовий", "Сержант", "Старший сержант", "Лейтенант", "Старший лейтенант", "Капітан"};
        
        String name = names[(int)(Math.random() * names.length)] + " " + surnames[(int)(Math.random() * surnames.length)];
        String rank = ranks[(int)(Math.random() * ranks.length)];
        
        return new Firefighter(name, rank);
    }
    
    @Override
    protected boolean canBoard(Firefighter passenger) {
        return true; // Пожежна машина може перевозити тільки пожежників
    }
}
