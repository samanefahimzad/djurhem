public class Katt extends Djur {

    public Katt(String namn, int vikt) {
        super(namn, vikt);
    }

    @Override
    public void latSig() {
        System.out.println(getNamn() + " jamar");
    }

    public void skotselbehov() {
        System.out.println(getNamn() + " behöver en kattlåda.");
    }
}