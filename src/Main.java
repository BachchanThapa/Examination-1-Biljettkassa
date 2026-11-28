public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Välkommen till Filmstaden Karlstad!");
        System.out.println("========================================");

        Barn barn1 = new Barn();
        barn1.setRabatt(25);
        barn1.showInfo();
        System.out.println("=================================");
        System.out.println("Remaining tickets : " + Biljett.getLedigaBiljetter() + " seats");
        System.out.println("=================================");

        Vuxen vuxen25 = new Vuxen();
        vuxen25.setRabatt(25);
        vuxen25.setRabatt(55);


        vuxen25.showInfo();

        System.out.println("=================================");
        System.out.println("Remaining tickets : " + Biljett.getLedigaBiljetter() + " seats");
        System.out.println("=================================");

    }
}

/*
    Vuxen vuxen25 = new Vuxen();
    vuxen25.setRabatt(25);
    vuxen25.setRabatt(15);

    The latest valid value will prevail.
    Java executes these lines from top to bottom.
    Since we use this.rabatt = rabatt and not +=,
    the new discount replaces the previous one
    instead of adding to it.

    In this example, the final discount will be 15%.
    If the new value is invalid, the previous
    valid discount will remain unchanged.
*/