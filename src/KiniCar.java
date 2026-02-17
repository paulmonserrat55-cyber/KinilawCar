public class KiniCar {

    // Attributes (private for encapsulation)
    private String brand;
    private String name;
    private String color;
    private int speed;

    // Constructor
    public KiniCar() {
        this.speed = 0;
    }

    // Methods
    public void start() {
        System.out.println(name + " is starting.");
    }

    public void accelerate() {
        speed += 10;
        System.out.println(name + " is accelerating. Speed: " + speed + " km/h");
    }

    public void brake() {
        speed -= 5;
        if (speed < 0) speed = 0;
        System.out.println(name + " is braking. Speed: " + speed + " km/h");
    }

    public void stop() {
        speed = 0;
        System.out.println(name + " has stopped.");
    }

    // Getters
    public String getBrand() {
        return brand;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public int getSpeed() {
        return speed;
    }

    // Setters
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setColor(String color) {
        this.color = color;
    }
}