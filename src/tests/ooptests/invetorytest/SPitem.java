package tests.ooptests.invetorytest;

public class SPitem {
    private String name;  //declaring the variable name as a string
    private int quantity;  //declaring the variable quantity as an integer

    public SPitem(String name, int quantity) {  //creating a constructor for the Items class that takes in a name and quantity as parameters
        this.name = name;
        this.quantity = quantity;
    }

    public String getName() {  //building a getter method for the name variable
        return name;
    }
    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {  //overriding the toString method to return the name and quantity of the item
        return "Item:" + name + " , Quantity: " + quantity;
    }
}
