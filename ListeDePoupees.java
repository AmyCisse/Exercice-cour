import java.util.LinkedList;

public class ListeDePoupees extends LinkedList<PoupeeRusse> {

    @Override
    public boolean add(PoupeeRusse p) {
        //  Vérifie que la poupée n'appartient pas déjà à une autre liste
        if (p.getListeParent() != null && p.getListeParent() != this) {
            System.out.println("La poupée " + p.getTaille() + " appartient déjà à une autre liste !");
            return false;
        }

        //  Si la liste est vide
        if (this.isEmpty()) {
            if (p.estOuverte() && p.estVide()) {
                p.setListeParent(this);
                return super.add(p);
            } else {
                System.out.println(" Impossible d’ajouter : la poupée doit être ouverte et vide.");
                return false;
            }
        }

        PoupeeRusse derniere = this.getLast();

        if (!derniere.estOuverte() &&
                derniere.getTaille() < p.getTaille() &&
                p.estOuverte() && p.estVide()) {

            p.setListeParent(this);
            return super.add(p);

        } else {
            System.out.println(" Conditions non respectées pour ajouter la poupée " + p.getTaille());
            return false;
        }
    }
}

