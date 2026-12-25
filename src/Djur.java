public abstract class Djur {

    private final String namn;
    private int vikt;

    public Djur(String namn, int vikt) {
        this.namn = namn;
        this.vikt = vikt;
    }

    public String getNamn() {
        return namn;
    }

    public int getVikt() {
        return vikt;
    }

    public void setVikt(int nyVikt) {
        if (nyVikt > 0) {
            vikt = nyVikt;
        } else {
            System.out.println("Kan inte sätta vikten till " + nyVikt
                    + " kg. Vikten är fortfarande " + vikt + " kg.");
        }
    }
    public abstract void latSig();
}
