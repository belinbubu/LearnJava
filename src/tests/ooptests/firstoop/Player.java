package tests.ooptests.firstoop;

public class Player {

    //steve
    String name = "Steve";
    String role = "Farmer";
    int health = 100;
    int experience = 0;
    Player() {
        name = "Steve";
        role = "Farmer";
        health = 100;
        experience = 0;
    }

    void cammina() {
        System.out.println(name + " sta camminando");
    }

    int damage(int danno) {
        return health - danno;
    }
    int heal(int cura) {
        return health + cura;
    }
    int gainExperience(int exp) {
        return experience + exp;
    }
    String changeRole(String newRole) {
        return role = newRole;
    }
}