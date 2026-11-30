# Examination-1-Biljettkassa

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