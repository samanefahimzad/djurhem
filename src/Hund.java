public class Hund extends Djur {

    public Hund(String namn, int vikt) {
        super(namn, vikt);
    }

    @Override
    public void latSig() {
        System.out.println(getNamn() + " skäller");
    }

    public void skotselbehov() {
        System.out.println(getNamn() + " behöver leka varje dag.");
    }
}