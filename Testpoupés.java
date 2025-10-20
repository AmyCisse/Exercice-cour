public class Testpoupés {
    public static void main(String[] args) {
        // Création de poupées
        PoupeeRusse p1 = new PoupeeRusse(5);
        PoupeeRusse p2 = new PoupeeRusse(8);
        PoupeeRusse p3 = new PoupeeRusse(10);

        // Création de la liste
        ListeDePoupees liste = new ListeDePoupees();

        System.out.println("\n--- TEST AJOUT ---");
        liste.add(p1);
        p1.fermer();
        liste.add(p2);
        p2.fermer();
        liste.add(p3);

        System.out.println("\nContenu final de la liste :");
        for (PoupeeRusse p : liste) {
            System.out.println(p);
        }

        // Test d’une deuxième liste
        ListeDePoupees autreListe = new ListeDePoupees();
        autreListe.add(p1); // Refusé (déjà dans la première liste)
    }
}
