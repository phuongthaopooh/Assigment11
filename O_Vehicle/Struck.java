package O_Vehicle;

import java.util.Scanner;

public class Struck extends Vehicle {

    private double loadCapacity;
    private double distance;

    public Struck() {

    }

    public Struck(double loadCapacity) {
        this.loadCapacity = loadCapacity;
        this.distance = distance;
    }

    public double getLoadCapacity() {
        return loadCapacity;
    }

    public void setLoadCapacity(double capacity) {
        this.loadCapacity = loadCapacity;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }
    Scanner scanner = new Scanner(System.in);

    @Override
    public void addVehicle() {
        super.addVehicle();
        System.out.print("LoadCapacity:");
        setLoadCapacity(scanner.nextDouble());
    }

    @Override
    public void updateVehicle() {
        super.updateVehicle();
        System.out.print("Distance:");
        setDistance(scanner.nextDouble());
    }

    @Override
    public void displayDetials() {
        super.displayDetials();
        System.out.println(",LoadCapacity:" + getLoadCapacity());
        System.out.println(",Distance:" + getDistance());
    }
}
