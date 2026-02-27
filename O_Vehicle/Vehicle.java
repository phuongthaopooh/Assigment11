package O_Vehicle;

import java.util.*;

public abstract class Vehicle implements IVehicle {

    private String id;
    private String brand;
    private String model;
    private int rentalDays;
    private double rentalPricePerDay;

    public Vehicle() {

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        this.rentalDays = rentalDays;
    }

    public double getRentalPricePerDay() {
        return rentalPricePerDay;
    }

    public void setRentalPricePerDay(double rentalPricePerDay) {
        this.rentalPricePerDay = rentalPricePerDay;
    }

    public Vehicle(String id, String brand, String model, int rentalDays, double rentalPriceDay) {
        this.brand = brand;
        this.id = id;
        this.model = model;
        this.rentalDays = rentalDays;
        this.rentalPricePerDay = rentalPriceDay;
    }
    Scanner scanner = new Scanner(System.in);

    @Override
    public void addVehicle() {
        System.out.print(" Id: ");
        setId(scanner.nextLine());
        System.out.print(" Brand: ");
        setBrand(scanner.nextLine());
        System.out.print(" Model: ");
        setModel(scanner.nextLine());
        System.out.print(" RentalDays: ");
        setRentalDays(scanner.nextInt());
        System.out.print("rentalPricePerDay : ");
        setRentalPricePerDay(scanner.nextDouble());

    }

    @Override
    public void updateVehicle() {
        scanner.nextLine();
        System.out.print(" Id: ");
        setId(scanner.nextLine());
        System.out.print(" Brand: ");
        setBrand(scanner.nextLine());
        System.out.print(" Model: ");
        setModel(scanner.nextLine());
        System.out.print(" RentalDays: ");
        setRentalDays(scanner.nextInt());
        System.out.print("rentalPricePerDay : ");
        setRentalPricePerDay(scanner.nextDouble());
    }

    @Override
    public void displayDetials() {
        System.out.println("id :" + getId()
                + ",Brand:" + getBrand()
                + ",Model:" + getModel()
                + ",RentalDays:" + getRentalDays()
                + ",rentalPricePerDay:" + getRentalPricePerDay());
    }
}
