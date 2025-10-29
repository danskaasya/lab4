/**
 * Поліцейський
 */
public class PoliceOfficer extends Person {
    private String badgeNumber;
    
    public PoliceOfficer(String name, String badgeNumber) {
        super(name);
        this.badgeNumber = badgeNumber;
    }
    
    public String getBadgeNumber() {
        return badgeNumber;
    }
    
    @Override
    public String toString() {
        return super.toString() + " (номер жетона: " + badgeNumber + ")";
    }
}
