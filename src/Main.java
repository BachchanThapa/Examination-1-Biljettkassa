public class Main {
    public static void main(String[] args) {
        System.out.println("\n========================================");
        System.out.println("  Välkommen till Filmstaden Karlstad!");
        System.out.println("========================================");

        // PART 1 - Testing individual ticket objects,
        // inheritance, discount rules and seat availability.

        Barn barn10 = new Barn();
        barn10.setRabatt(50);
        Barn barn13 = new Barn();
        barn13.setRabatt(25);
        Barn barn17 = new Barn(); // No Rabatt

        barn10.showInfo();
        barn13.showInfo();
        barn17.showInfo();

        System.out.println("=================================");
        System.out.println("Remaining tickets : " + Biljett.getLedigaBiljetter() + " seats");
        System.out.println("=================================\n");

        Vuxen vuxen25 = new Vuxen();
        vuxen25.setRabatt(15);
        vuxen25.setRabatt(25); // over-write the early discount.
        vuxen25.setRabatt(55); // Since this is invalid the last one (25) is still in effect.

        vuxen25.showInfo();


        System.out.println("=================================");
        System.out.println("Remaining tickets : " + Biljett.getLedigaBiljetter() + " seats");
        System.out.println("=================================");


        // PART 2 - Polymorphism and family booking.

        System.out.println("\n========================================");
        System.out.println("        FAMILY BOOKING - SUPERMAN");
        System.out.println("========================================");

        // Let us  implement our family booking here.
        Vuxen vuxen40 = new Vuxen();
        Vuxen vuxen35 = new Vuxen();
        Barn barn11 = new Barn();
        Barn barn08 = new Barn();
        // Rabatt
        vuxen40.setRabatt(25);
        vuxen35.setRabatt(25);
        barn11.setRabatt(50);
        barn08.setRabatt(50);
        // Polymorphism - Calling the same method with objects from different subclasses.
//        show(vuxen40);
//        show(vuxen35);
//        show(barn11);
//        show(barn08); // Now we make an array of these different types of tickets

        Biljett[] familj = {vuxen40, vuxen35, barn11, barn08};
        // & let us also calculate the total price for the tickets
        int totalFamiljPris = 0;
        // Polymorphism - Process different ticket types using the same method inside a loop.
        for (Biljett biljett : familj) {
            show(biljett);
            totalFamiljPris += biljett.getSlutpris(); // the prices will add up in loop
        }
        System.out.println("Total family price: " + totalFamiljPris + " kr \n");


        System.out.println("=================================");
        System.out.println("Remaining tickets : " + Biljett.getLedigaBiljetter() + " seats");
        System.out.println("=================================\n");

        // PART 3 - Polymorphism and 3G_Boys booking.

        System.out.println("\n========================================");
        System.out.println("        3G_Boys - SUPER MARIO");
        System.out.println("========================================");

        // Let us  implement our 3G_Boys booking here.
        // Now here we use the newly created Pensionar class along with the earlier classes
        Pensionar granddad = new Pensionar();
        granddad.setRabatt(50);
        Vuxen dad = new Vuxen();
        Barn son = new Barn();
        son.setRabatt(50);

        // Making an array of three types of classes here
        Biljett[] boys3G = {granddad, dad, son};
        // And let us calculate the total biljett price
        int totalboys3GPris = 0;
        // Now polymorphism- Process different tickets types using the same method inside the loop.
        for (Biljett biljett : boys3G) {
            show(biljett);
            totalboys3GPris += biljett.getSlutpris();
        }

        System.out.println("Total 3G Boys price : " + totalboys3GPris + " kr \n");


        System.out.println("=================================");
        System.out.println("Remaining tickets : " + Biljett.getLedigaBiljetter() + " seats");
        System.out.println("=================================\n");
    }

    // Polymorphism - This method can receive objects
    // from any concrete subclass of Biljett.
    public static void show(Biljett biljett) {

        biljett.showInfo();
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