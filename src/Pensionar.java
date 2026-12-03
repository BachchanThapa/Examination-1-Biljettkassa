public class Pensionar extends Biljett {
    public Pensionar() {
        super("Pensionar", 70);
    }

    @Override
    public void showInfo() {

        System.out.println("Biljett Type: " + getBiljett());
        System.out.println("Your seat nr. : " + getBiljettId());
        System.out.println("Grundpris: " + getGrundpris());
        // Show discount info iff a discount applied.
        if (getRabatt() > 0) {
            System.out.println("Rabatt: " + getRabatt() + "%");
            System.out.println("New price : " + getSlutpris() + " kr");
        }
        // extra line
        System.out.println();

    }
}
