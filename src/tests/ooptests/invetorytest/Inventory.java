package tests.ooptests.invetorytest;
import java.util.ArrayList;

public class Inventory {
    private ArrayList<SPitem> SPitems;  //declaring the variable items as an ArrayList of Items objects
    public Inventory() {  //creating a constructor for the Inventory class that initializes the items ArrayList
        SPitems = new ArrayList<>();
    }

    public void addItem(SPitem SPitem) {  //creating a method to add an item to the inventory
        SPitems.add(SPitem);
    }
    public void displayInventory() {  //creating a method to display the items in the inventory
        System.out.println("Inventory:");
        for (SPitem SPitem : SPitems) {
            ///System.out.println("Item: " + SPitem.getName() + " , Quantity: " + SPitem.getQuantity());
            System.out.println(SPitem.toString());
        }
    }
}
