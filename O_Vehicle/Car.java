
package O_Vehicle;

import java.util.Scanner;


public class Car extends Vehicle {
    private int numberOfSeats;
    private  String fuelType;
    public  Car (){
        
    }
    public Car (int numberOfSeats){
       this.numberOfSeats = numberOfSeats;
    }
    public Car (String fuelType){
        this.fuelType = fuelType;
    }
    public int getNumberOfSeats(){
       return numberOfSeats;
   }
    public void setNumberOfSeats (int numberOfSeats){
        this.numberOfSeats = numberOfSeats;
    }
    public String getFuelType(){
        return fuelType;
    }
    public void setFuelType (String fuelType){
        this.fuelType = fuelType;
    }
    Scanner scanner = new Scanner(System.in);
    @Override
    public void addVehicle(){
        super.addVehicle();
        System.out.print("numberOfSeats:");
        setNumberOfSeats(scanner.nextInt());
        System.out.print("fuelType:");
        setFuelType(scanner.nextLine());
    }
    @Override
    public void updateVehicle(){
        super.updateVehicle();
        System.out.print("numberOfSeats:");
        setNumberOfSeats(scanner.nextInt());
        System.out.print("fuelType:");
        setFuelType(scanner.nextLine());
    }
    @Override 
    public void displayDetials (){
        super.displayDetials();
        System.out.println(",numberOfSeats:" + getNumberOfSeats());
        System.out.println(",fuelType:" + getFuelType());
    }
}
