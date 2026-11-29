/*
NAME: ISABELLA NAA DEDEI GODSON-AMAMOO
ID: 22488850
LAB ONE
 */

import java.util.ArrayList;
public class ServiceCenter {
    private ArrayList<Vehicle> vehicles;

    public ServiceCenter(){
        vehicles = new ArrayList<>();
    }

    public void registerVehicle(Vehicle vehicle){
        if (findVehicle(vehicle.getVehicleId()) == null) {
            vehicles.add(vehicle);
            System.out.println("vehicle registered successfully");
            }
        else {
            System.out.println("vehicle already exists");
        }
    }
public Vehicle findVehicle(String vehicleID){
        for (Vehicle vehicle: vehicles){
            if(vehicle.getVehicleId().equals(vehicleID)){
                return vehicle;
            }
        }
        return null;
}
      public void startVehicleService(String vehicleID){
        Vehicle vehicle = findVehicle(vehicleID);
        if(vehicle != null){
            vehicle.startService();
            System.out.println("Service started for vehicle" + vehicleID);
        }
        else{
            System.out.println("Vehicle not found");
      }

    }
    public void addCostToService(String vehicleID , double amount){
        Vehicle vehicle = findVehicle(vehicleID);

        if(vehicle != null){
            vehicle.addServiceCost(amount);
        }
        else{
            System.out.println("Vehicle is not found");
        }
    }
public void completeVehicleService(String vehicleID){
        Vehicle vehicle = findVehicle(vehicleID);

        if(vehicle != null){
            vehicle.completeService();
        }
        else {
            System.out.println("Vehicle not found");
        }
}
public void displayAllVehicles(){
        for(Vehicle vehicle : vehicles){
            System.out.println(vehicle);
        }

}
   public void displayVehiclesAwaitingService(){
       System.out.println("\nVehicles Awaiting Service:");
       boolean found = false;

       for(Vehicle vehicle : vehicles){
           if(!vehicle.getServiceCompleted()){
               System.out.println(vehicle);
               found = true;
           }
       }
       if(!found){
           System.out.println("No vehicles awaiting service");
       }
   }
 public double calculateTotalServiceRevenue(){
        double total = 0;
        for (Vehicle vehicle : vehicles){
            total += vehicle.getServiceCost();
        }
        return total;
 }


}

    

