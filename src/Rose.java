public class Rose extends flowers {

    private String typeOfRose;
    private int thornsCount;

    public Rose(String color, int quantity, String typeOfRose, int thornsCount) {
        super(color, quantity);
        this.typeOfRose = typeOfRose;
        this.thornsCount = thornsCount;
    }

    public String getTypeOfRose() {
        return typeOfRose;
    }

    public void setTypeOfRose(String typeOfRose) {
        this.typeOfRose = typeOfRose;
    }

    public int getThornsCount() {
        return thornsCount;
    }

    public void setThornsCount(int thornsCount) {
        this.thornsCount = thornsCount;
    }

    @Override
    public String toString() {
        return super.toString() + "\n- Rose" +
                "\ntype of rose: " + typeOfRose +
                "\nthorns count: " + thornsCount;
    }
}
