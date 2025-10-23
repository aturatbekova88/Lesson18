public class Peony extends flowers {

    private int petals;
    private String bloomingTime;

    public Peony(String color, int quantity, int petals, String bloomingTime) {
        super(color, quantity);
        this.petals = petals;
        this.bloomingTime = bloomingTime;
    }

    public int getPetals() {
        return petals;
    }

    public void setPetals(int petals) {
        this.petals = petals;
    }

    public String getBloomingTime() {
        return bloomingTime;
    }

    public void setBloomingTime(String bloomingTime) {
        this.bloomingTime = bloomingTime;
    }

    @Override
    public String toString() {
        return super.toString() + "\n- Peony" +
                "\npetals: " + petals +
                "\nblooming time: " + bloomingTime;
    }

}
