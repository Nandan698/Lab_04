class Car {
    private String model;
    private String brand;
    private int year;
    private double price;
    private String color;
    private int quantity;
    public Car(String model, String brand, int year, double price, String color, int quantity) {
        this.model = model;
        this.brand = brand;
        this.year = year;
        this.price = price;
        this.color = color;
        this.quantity = quantity;
    }
    public String getModel() { return model; }
    public String getBrand() { return brand; }
    public int getQuantity() { return quantity; }
    public void setModel(String model) { this.model = model; }
    public void setPrice(double price) { this.price = price; }
    public void delivery() {
        this.quantity++;
    }
    public void sell() {
        if (this.quantity > 0) {
            this.quantity--;
        } else {
            System.out.println("Error: Out of stock!");
        }
    }
    @Override
    public String toString() {
        return "Car Info: " + brand + " " + model + " | Year: " + year +
                " | Price: $" + price + " | Quantity: " + quantity;
    }
}
public class task_2 {
    public static void main(String[] args) {
        Car myCar = new Car("Chiron", "Bugatti", 2023, 3000000.0, "Blue", 5);
        System.out.println("Initial State:");
        System.out.println(myCar.toString());
        myCar.sell();
        System.out.println("\nOne car sold...");
        System.out.println("Current Model: " + myCar.getModel());
        System.out.println("Remaining Quantity: " + myCar.getQuantity());
        myCar.setPrice(3100000.0);
        System.out.println("Price updated.");
        System.out.println("\nFinal State:");
        System.out.println(myCar.toString());
    }
}