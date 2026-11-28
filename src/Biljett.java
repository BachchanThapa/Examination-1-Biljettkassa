public abstract class Biljett {
    private final String biljett;
    private final int grundpris;
    private int rabatt;

    // We count the tickets created because our cinema has 50 seats.
    private static int antalBiljetter = 0;
    private final int biljettId;

    // Business rules: maximum cinema capacity and allowed discount.
    private static final int MAX_BILJETTER = 50; // I am not implementing overbooking prevention in this phase.
    private static final int MAX_RABATT = 50;

    public Biljett(String biljett, int grundpris) {
        this.biljett = biljett;
        this.grundpris = grundpris;
        this.rabatt = 0; // Initially there's no discount

        antalBiljetter++;
        this.biljettId = antalBiljetter;
    }

    // Since the fields are private, we use getters to access their values from outside the class.
    public String getBiljett() {
        return biljett;
    }

    public int getGrundpris() {
        return grundpris;
    }

    // Getter - Read the discount
    public int getRabatt() {
        return rabatt;
    }

    // Setter - Changes the discount only if the value is valid.
    public void setRabatt(int rabatt) {
        if (rabatt >= 0 && rabatt <= MAX_RABATT) {
            this.rabatt = rabatt;
        } else {
            System.out.println("Ogiltig rabatt! Ange 0-50%.");
        }
    }

    public int getSlutpris() {
        return grundpris - (grundpris * rabatt / 100);
    }

    public int getBiljettId() {
        return biljettId;
    }

    // Static getter - Returns the total number of tickets. created across all ticket objects.
    public static int getAntalBiljetter() {
        return antalBiljetter;
    }

    // Checking the remaining tickets
    public static int getLedigaBiljetter() {
        return MAX_BILJETTER - antalBiljetter;
    }

    // Abstract method - Defines a common requirement for every concrete ticket subclass.
    public abstract void showInfo();
}








/* For adding up different rabat and still hold under the limit of MAX_RABATT
/*
Alternative solution:
If the cinema allows customers to combine different discounts,
we can use += instead of = and check that the total discount
does not exceed MAX_RABATT.

Not used in this project because we allow only one
active discount per ticket.
*/
/* public void setRabatt(int rabatt) {
    if (rabatt >= 0 && rabatt <= MAX_RABATT
            && this.rabatt + rabatt <= MAX_RABATT) {

        this.rabatt += rabatt;

    } else {
        System.out.println("Ogiltig rabatt! Max 50% totalt.");
    }
}
* */