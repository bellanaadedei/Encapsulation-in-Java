/*
NAME: ISABELLA NAA DEDEI GODSON-AMAMOO
ID: 22488850
LAB ONE
 */
public class Main {
    public static void main(String[] args) {

        ServiceCenter serviceCenter = new ServiceCenter();

        Vehicle vehicle1 =
                new Vehicle(
                        "ID-101",
                        "ABC-211",
                        "Nick Morgan",
                        "Truck"
                );

        Vehicle vehicle2 =
                new Vehicle(
                        "ID-102",
                        "NXY-223",
                        "Ama Addae",
                        "MotorBike"
                );

        Vehicle vehicle3 =
                new Vehicle(
                        "ID-103",
                        "QWA-865",
                        "Velvet Asare",
                        "Convertible"
                );

        Vehicle vehicle4 =
                new Vehicle(
                        "ID-104",
                        "WYZ-540",
                        "Nelly Hackman",
                        "Station Wagon"
                );

        serviceCenter.registerVehicle(vehicle1);
        serviceCenter.registerVehicle(vehicle2);
        serviceCenter.registerVehicle(vehicle3);
        serviceCenter.registerVehicle(vehicle4);

        serviceCenter.registerVehicle(vehicle1);

        serviceCenter.displayAllVehicles();

        serviceCenter.startVehicleService("ID-101");
        serviceCenter.startVehicleService("ID-102");
        serviceCenter.startVehicleService("ID-103");

        serviceCenter.addCostToService("ID-101", 150.00);
        serviceCenter.addCostToService("ID-101", 75.50);

        serviceCenter.addCostToService("ID-102", 300.00);
        serviceCenter.addCostToService("ID-102", 50.00);

        serviceCenter.addCostToService("ID-103", 80.00);
        serviceCenter.addCostToService("ID-103", 20.00);

        serviceCenter.addCostToService("ID-101", -50.00);
        serviceCenter.addCostToService("ID-102", 0.00);

        serviceCenter.completeVehicleService("ID-104");

        serviceCenter.completeVehicleService("ID-101");
        serviceCenter.completeVehicleService("ID-102");
        serviceCenter.completeVehicleService("ID-103");


        serviceCenter.displayVehiclesAwaitingService();

        System.out.println("\nTotal Service Revenue: "
                + serviceCenter.calculateTotalServiceRevenue());
    }
}
