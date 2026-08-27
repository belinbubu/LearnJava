package tests.ooptests.firstoop;

public class ObjectsMain {
    public static void objectsActivator() {
        //activateClassico();
        activatePersone();
        //activateSteve();
    }
    public static void activateClassico() {
        Hambuger classico = new Hambuger("Classico", "moucca", "00", true, "iceberg", 17);
        classico.stampHamburger();
    }
    public static void activatePersone() {
        Studente studente1 = new Studente("Matteo", 14, "Scienze", new int[]{3, 4, 9});
        System.out.println(studente1);
        studente1.alzaMano();

        Persona giorgio = new Persona("Giorgio", "mantenuto", 47, false);
        //System.out.println(giorgio);
        Persona marco = new Persona("Marco", "fabbro", 25, true);
        Persona lucia = new Persona("Lucia", "insegnante", 44, true);

        Persona[] gente = {giorgio, marco, lucia};

        System.out.println(gente[2]);
        System.out.println(gente[0].piaceMontagna);
        Persona.mostra();

        giorgio.saluta(lucia);
    }
    public static void activateSteve() {
        Player steve = new Player();
        System.out.println("\nPlayer created: " + steve.name + ", Role: " + steve.role + ", Health: " + steve.health + ", Experience: " + steve.experience);
        steve.cammina();
        steve.health = steve.damage(20);
        System.out.println("After taking damage, Health: " + steve.health);
    }
}
