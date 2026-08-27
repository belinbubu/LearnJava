package tests.ooptests.invetorytest;

public class SBweapons extends SPitem {
    private int damage;
    private String creator;

    public SBweapons(String name, String creator, int damage, int quantity) {
        super(name, quantity);
        this.damage = damage;
        this.creator = creator;
    }

    public int getDamage() {
        return damage;
    }
    public String getCreator() {
        return creator;
    }

    @Override
    public String toString() {
        return "Weapon: " + getName() + " , Creator: " + creator + " , Damage: " + damage + " , Quantity: " + getQuantity();
    }
}
