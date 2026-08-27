package tests.ooptests.invetorytest;

public class SBfruit extends SPitem {
    private String specie;

    public SBfruit(String name, String specie, int quantity) {
        super(name, quantity);
        this.specie = specie;
    }

    public String getSpecie() {
        return specie;
    }

    @Override
    public String toString() {
        return "Fruit: " + getName() + " , Specie: " + specie + " , Quantity: " + getQuantity();
    }
}
