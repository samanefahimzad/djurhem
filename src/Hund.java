public class Hund extends Djur {
    public static final int MAX_PLATSER = 20;
    private static int antalHundar = 0;

    public Hund(String namn, int vikt) {
        super(namn, vikt);
        antalHundar++;
    }
    public static int getAntalHundar() {
        return antalHundar;
    }

    @Override
    public void latSig() {
        System.out.println(getNamn() + " skäller");
    }

    public void skotselbehov() {
        System.out.println(getNamn() + " behöver leka varje dag.");
    }
}