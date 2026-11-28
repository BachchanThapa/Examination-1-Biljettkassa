public class Vuxen extends Biljett {
    public Vuxen() {
        super("Vuxen", 100);
    }

    @Override
    public void showInfo() {

        System.out.println(getBiljett());
        System.out.println(getGrundpris());
        System.out.println(getRabatt());
        System.out.println(getBiljettId());
    }

}