import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create KiniCar object
        KiniCar myCar = new KiniCar();

        // Enter car information
        System.out.print("Enter car brand: ");
        myCar.setBrand(input.nextLine());

        System.out.print("Enter car name: ");
        myCar.setName(input.nextLine());

        System.out.print("Enter car color: ");
        myCar.setColor(input.nextLine());

        // Display car information
        System.out.println("\nCar Information:");
        System.out.println("Brand: " + myCar.getBrand());
        System.out.println("Name: " + myCar.getName());
        System.out.println("Color: " + myCar.getColor());

        // Demonstrate car methods
        System.out.println("\nCar Actions:");
        myCar.start();
        myCar.accelerate();
        myCar.brake();
        myCar.stop();

        input.close();
    }
}