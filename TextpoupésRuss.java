public class TextpoupésRuss {
    public static void main(String[] args) {
        PoupésRuss p1 = new PoupésRuss(10);
        PoupésRuss p2 = new PoupésRuss(7);

        p1.ouvrir();
        p2.fermer();
        p2.placerDans(p1);
        p1.fermer();

        System.out.println(p1);
        System.out.println(p2);
    }
}
