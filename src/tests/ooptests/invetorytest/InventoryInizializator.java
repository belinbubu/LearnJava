package tests.ooptests.invetorytest;

public class InventoryInizializator {
    public static void inizializator() {
        Inventory inventory = new Inventory(); //stai creando un oggetto Inventory chiamato inventory, con il valore di un nuovo oggetto Inventory.
                                                // Questo oggetto inventory può essere utilizzato per accedere ai metodi e alle proprietà della classe Inventory.

        SPitem item1 = new SPitem("Generic", 20); //stai creando un oggetto Item chiamato Item1, con il valore di un nuovo oggetto Item.
                                             // Questo oggetto Item1 rappresenta un oggetto con il nome "Generic" e la quantità 20.
        SBfruit Apples = new SBfruit("Mele", "Golden", 5);
        SBfruit Bananas = new SBfruit("Banane", "Chicas", 3);
        SBweapons Fucile = new SBweapons("Fucile", "Benelli", 184, 1);
        SBweapons Dagger = new SBweapons("Coltello", "Excalibur", 55, 1);

        inventory.addItem(item1); //stai chiamando il metodo addItem sull'oggetto inventory, passando l'oggetto Apples come argomento.
        inventory.addItem(Fucile);
        inventory.addItem(Dagger);
        inventory.addItem(Apples);
        inventory.addItem(Bananas);

        inventory.displayInventory(); //stai chiamando il metodo displayInventory sull'oggetto inventory, che stamperà a schermo gli oggetti presenti nell'inventario.
    }
}
