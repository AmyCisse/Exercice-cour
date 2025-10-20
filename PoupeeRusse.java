public class PoupeeRusse {
    private int taille;
    private boolean ouverte;
    private PoupeeRusse contient;    // la poupée contenue
    private PoupeeRusse dans;        // la poupée qui la contient
    private ListeDePoupees listeParent; // liste à laquelle elle appartient (agrégation)

    // 🔹 Constructeur
    public PoupeeRusse(int taille) {
        this.taille = taille;
        this.ouverte = true;  // on la crée ouverte par défaut
        this.contient = null;
        this.dans = null;
        this.listeParent = null;
    }

    // 🔹 Getters
    public int getTaille() {
        return taille;
    }

    public boolean estOuverte() {
        return ouverte;
    }

    public boolean estVide() {
        return contient == null;
    }

    public ListeDePoupees getListeParent() {
        return listeParent;
    }

    // 🔹 Setters (utilisés par ListeDePoupees)
    public void setListeParent(ListeDePoupees liste) {
        this.listeParent = liste;
    }

    // 🔹 Méthodes d’action
    public void ouvrir() {
        if (!ouverte && dans == null) {
            ouverte = true;
            System.out.println(" La poupée " + taille + " est ouverte.");
        } else {
            System.out.println(" Impossible d’ouvrir la poupée " + taille + ".");
        }
    }

    public void fermer() {
        if (ouverte && dans == null) {
            ouverte = false;
            System.out.println(" La poupée " + taille + " est fermée.");
        } else {
            System.out.println(" Impossible de fermer la poupée " + taille + ".");
        }
    }

    @Override
    public String toString() {
        return "Poupée(taille=" + taille +
                ", ouverte=" + ouverte +
                ", vide=" + (contient == null) +
                ", liste=" + (listeParent != null ? "assignée" : "aucune") + ")";
    }
}

