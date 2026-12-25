public class Main {

    public static void main(String[] args) {

        Hund ludde = new Hund("Ludde", 12);
        Katt misse = new Katt("Misse", 5);
        Hund fia = new Hund("Fia", 10);

        ludde.setVikt(0);

        System.out.println("Vikten är " + ludde.getVikt() + " kg");

        ludde.setVikt(14);
        System.out.println("Vikten är " + ludde.getVikt() + " kg");

        System.out.println("Vikten är " + misse.getVikt() + " kg");

        lat(fia);
        lat(ludde);
        lat(misse);

        ludde.skotselbehov();
        misse.skotselbehov();

        for (int i = 1; i <= 3; i++) {
            System.out.println("Lek " + i + ": " + ludde.getNamn() + " leker");
        }

        System.out.println(ludde.getNamn() + " och " + misse.getNamn());

        System.out.println("Antal hundar på hemmet: " + Hund.getAntalHundar());

        System.out.println("Hemmet har plats för " + Hund.MAX_PLATSER);
    }

    public static void lat(Djur d) {
        d.latSig();
    }
}