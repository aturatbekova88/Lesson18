public class flowers {

    private String color;
    private int quantity;

    public flowers(String color, int quantity) {
        this.color = color;
        this.quantity = quantity;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getFlowers() {
        return "=== Flowers ===";
    }

    @Override
    public String toString() {
        return "quantity: " + quantity +
                "\ncolor: " + color;
    }
}



