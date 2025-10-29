/**
 * Пожежник
 */
public class Firefighter extends Person {
    private String rank;
    
    public Firefighter(String name, String rank) {
        super(name);
        this.rank = rank;
    }
    
    public String getRank() {
        return rank;
    }
    
    @Override
    public String toString() {
        return super.toString() + " (звання: " + rank + ")";
    }
}
