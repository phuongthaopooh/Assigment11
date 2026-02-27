package O_Vehicle;

import java.util.*;

public class VehicleList {

    ArrayList<Vehicle> vehicleList = new ArrayList<>();

    public void addVehicle(Vehicle vehicle) {
        vehicleList.add(vehicle);
    }

    public void updateVehicleById(String id) {
        for (int i = 0; i < vehicleList.size(); i++) {
            if (vehicleList.get(i).getId().equals(id)) {
                vehicleList.get(i).updateVehicle();
                return;

            }
        }
        System.out.println("Not found id:" + id);
    }

    public void deleteVehicleById(String id) {
        if (vehicleList.isEmpty()) {
            System.out.println("O room");
            return;
        }
        for (int i = 0; i < vehicleList.size(); i++) {
            if (vehicleList.get(i).getId().equals(id)) {
                vehicleList.remove(i);
                return;
            }
        }
        System.out.println("Not found id:" + id);
    }

    public void findVehicleById(String id) {
        for (int i = 0; i < vehicleList.size(); i++) {
            if (vehicleList.get(i).getId().equals(id)) {
                vehicleList.get(i).displayDetials();
                return;
            }
        }
        System.out.println("Not found id:" + id);
    }

    public void displayAllVehicles() {
        for (Vehicle vehicle : vehicleList) {
            vehicle.displayDetials();
        }
    }
}
