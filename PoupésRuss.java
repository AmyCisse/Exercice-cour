public class PoupésRuss {

    private int taille;
    private boolean ouverte;
    private PoupésRuss contient;
    private PoupésRuss dans;

    public PoupésRuss(int taille) {
        this.taille = taille;
        this.ouverte = false;
        this.contient = null;
        this.dans = null;
    }

    public void ouvrir() {
        if (!ouverte && dans == null) {
            ouverte = true;
            System.out.println("La poupée de taille " + taille + " est ouverte.");
        } else {
            System.out.println("Impossible d’ouvrir la poupée !");
        }
    }


    public void fermer() {
        if (ouverte && dans == null) {
            ouverte = false;
            System.out.println("La poupée de taille " + taille + " est fermée.");
        } else {
            System.out.println("Impossible de fermer la poupée !");
        }
    }

    public void placerDans(PoupésRuss p) {
        if (dans == null && p.contient == null && !ouverte && p.ouverte && taille < p.taille) {
            dans = p;
            p.contient = this;
            System.out.println("La poupée " + taille + " est placée dans la poupée " + p.taille + ".");
        } else {
            System.out.println("Impossible de placer la poupée " + taille + " dans la poupée " + p.taille + ".");
        }
    }

    public void sortirDe(PoupésRuss p) {
        if (dans == p && p.ouverte) {
            p.contient = null;
            dans = null;
            System.out.println("La poupée " + taille + " est sortie de la poupée " + p.taille + ".");
        } else {
            System.out.println("Impossible de sortir la poupée " + taille + " de la poupée " + p.taille + ".");
        }
    }

    // 🔹 Méthode d’affichage
    public String toString() {
        return "Poupée taille=" + taille +
                ", ouverte=" + ouverte +
                ", contient=" + (contient != null ? contient.taille : "aucune") +
                ", dans=" + (dans != null ? dans.taille : "aucune");
    }
}



