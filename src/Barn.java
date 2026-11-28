public class Barn extends Biljett {
    public Barn() {
        super("Barn", 70);
    }

    @Override
    public void showInfo() {

        System.out.println(getBiljett());
        System.out.println(getGrundpris());
        System.out.println(getRabatt());
        System.out.println(getBiljettId());
    }

}
