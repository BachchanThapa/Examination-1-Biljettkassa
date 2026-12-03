# Examination-1-Biljettkassa

## Examination – Grundläggande Java

This project is a simple cinema ticket system developed
using abstraction, encapsulation, inheritance, polymorphism,
validation, arrays and loops in Java.

### 1. Hur kör man programmet?

- Open the project in IntelliJ IDEA.
- Open Main.java inside the src folder.
- Run the program using the green Run button.
- The result is displayed in the Run window.

The program demonstrates:

- Individual ticket bookings.
- Family ticket bookings.
- Bookings with three different ticket types.
- Valid and invalid discounts.
- Total ticket prices and remaining seats.

#### Program output (selected examples)

**Example 1 – Invalid discount validation**

Attempted to apply a 55% discount. The invalid value
was rejected, and the previous valid discount of 25%
remained unchanged.

```text
Ogiltig rabatt! Ange 0-50%.
Biljett Type: Vuxen
Your seat nr. : 4
Grundpris: 100
Rabatt: 25%
New price : 75 kr

=================================
Remaining tickets : 46 seats
=================================
```

**Example 2 – Polymorphism with three ticket types (VG)**

```text
========================================
        3G_Boys - SUPER MARIO
========================================
Biljett Type: Pensionar
Your seat nr. : 9
Grundpris: 70
Rabatt: 50%
New price : 35 kr

Biljett Type: Vuxen
Your seat nr. : 10
Grundpris: 100

Biljett Type: Barn
Your seat nr. : 11
Grundpris: 70
Rabatt: 50%
New price : 35 kr

Total 3G Boys price : 170 kr

=================================
Remaining tickets : 39 seats
=================================
```

### 2. Felsökning

During development, I tried to create an object directly
from the abstract superclass Biljett.

```java
Biljett biljett1 = new Biljett("Vuxen", 100);
```

I received the following error:

'Biljett' is abstract; cannot be instantiated.

I understood that an abstract class cannot be instantiated
directly.

I solved this by creating objects from concrete subclasses
instead.

```java
Vuxen vuxen1 = new Vuxen();
```

I also learned that an abstract class can still be used
as a reference type for objects from its subclasses.

```java
Biljett vuxen1 = new Vuxen();
```

### 3. Hjälpmedel

I used the following resources during development:

- Teacher's course materials and exercises.
- IntelliJ IDEA and its error messages.
- ChatGPT for explanations, discussions, debugging,
  code examples and documentation support.

I developed the project step by step and tested the
implementation during each phase.

I made my own decisions regarding:

- The cinema ticket theme.
- Ticket categories and base prices.
- Cinema capacity of 50 seats.
- Discount validation between 0 and 50%.
- Replacing discounts instead of accumulating them.
- Using integer values for prices.
- Individual, family and three-generation bookings.

I tested different approaches to understand the logic
behind the code rather than only making the program work.

### 4. Ny sort (VG)

I added Pensionar as a third subclass of Biljett.

The new subclass has its own constructor and implements
the inherited abstract method showInfo().

The essential addition in Main is to create a Pensionar
object and pass its reference to the existing show() method.

In my implementation, I extended this into a
three-generation booking.

```java
Pensionar granddad = new Pensionar();
granddad.setRabatt(50);

Vuxen dad = new Vuxen();

Barn son = new Barn();
son.setRabatt(50);

Biljett[] boys3G = {granddad, dad, son};

int totalboys3GPris = 0;
for(Biljett biljett : boys3G){
  show(biljett);
  totalboys3GPris += biljett.getSlutpris();
}
```

The existing polymorphic method remained unchanged.

```java
public static void show(Biljett biljett) {
    biljett.showInfo();
}
```

No changes were needed in Biljett, Barn or Vuxen because
Pensionar inherits from the same superclass and implements
the same abstract method.

No new type-specific if statements or instanceof were needed.

This demonstrates how abstraction and polymorphism allow
the program to be extended with new ticket types without
modifying the existing polymorphic method.

---

## Personal Learning Notes – Step-by-Step Development

The following section documents my personal learning journey
throughout this project.

It includes the development steps, experiments, mistakes,
decisions and lessons learned.

I have kept these notes in the repository so that I can
revisit not only the finished code but also the development
process and the reasoning behind my implementation in the
future.

This section is separate from the required examination answers.

### Step 1 – Abstract superclass (Biljett)

- Created Biljett as an abstract superclass.
- Defined private fields, final values and static variables.
- Created a constructor, getters and a setter.
- Defined showInfo() as an abstract method.
- Tested creating an object directly from Biljett and received
  the error: 'Biljett' is abstract; cannot be instantiated.
- Learned that objects must be created from concrete subclasses.
- Used Biljett as a common foundation for inheritance and polymorphism.

### Step 2 – Subclasses and ticket availability

- Created Barn and Vuxen using inheritance (extends).
- Used super() to pass the ticket type and base price.
- Implemented the abstract method showInfo() using @Override.
- Used a shared static counter to count all created tickets.
- Used the ticket ID as the seat number.
- Calculated remaining seats from a total capacity of 50.

### Step 3 – Discount rules

- Implemented discount validation between 0 and 50%.
- Invalid discounts are rejected without changing the previous value.
- Created getSlutpris() to calculate the price after discount.
- Discount information is displayed only when a discount is applied.
- Tested both = and += in the setter.
- Chose = because discounts should replace each other, not accumulate.
- Tested valid, invalid, zero and repeated discounts.
- Used int for prices to keep calculations in whole kronor.

### Step 4 – Polymorphism and loops

- Created a common method show(Biljett biljett).
- Tested polymorphism using Barn and Vuxen objects.
- Collected different ticket types in a Biljett array.
- Used a for-each loop for two purposes:
    - Displaying each ticket using polymorphism.
    - Accumulating individual ticket prices using +=.
- Displayed the total family price outside the loop.
- Verified the total price of 220 kr.
- Verified the remaining 42 seats.
- Preserved earlier examples as learning references.

### Step 5 – VG extension (Pensionar)

- Created Pensionar as a third subclass of Biljett.
- Used extends and super() with a fixed base price of 70 kr.
- Implemented the abstract method showInfo() using @Override.
- Reused the existing polymorphic method show(Biljett biljett)
  without modifying it.
- Created a booking for three generations: grandfather, father and son.
- Collected all three ticket types in a Biljett array.
- Reused the for-each loop approach to display ticket information
  and calculate the total price.
- Verified the total price of 170 kr.
- Verified the remaining 39 seats.
- No instanceof or type-specific if statements were needed.
- Learned how abstraction and polymorphism make the program
  easy to extend with new ticket types.