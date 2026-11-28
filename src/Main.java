public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Välkommen till Filmstaden Karlstad!");
        System.out.println("========================================");

        Barn barn1 = new Barn();
        Barn barn2 = new Barn();
        Barn barn3 = new Barn();
        Barn barn7 = new Barn();
        Barn barn6 = new Barn();
        Barn barn4 = new Barn();
        Barn barn23 = new Barn();

        barn1.showInfo();


        Vuxen vuxe1 = new Vuxen();
        Vuxen vuxen25 = new Vuxen();

        vuxen25.showInfo();


        System.out.println("Remaining tickets : " + Biljett.getLedigaBiljetter() + " seats");

    }
}
