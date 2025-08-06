package org.example;

import java.util.List;

public class App {
    public static void main(String[] args) {
        TruckService truckService = new TruckService();

        Truck tata = new Truck("TATA", "2024", 1000, "Rohit");
        Truck volvo = new Truck("VOLVO", "2020", 500, "Virat");


        //Adding data
        truckService.addTruck(tata);
        truckService.addTruck(volvo);

        // Fetch
        Truck truck = truckService.getTruckById(1);
        System.out.println("Truck data: " + truck);

        // Update
        truck.setDriver_name("Rishabh");
        truckService.updateTruck(truck); // ✅ fixed casing
        System.out.println("Updated truck data: " + truckService.getTruckById(1));

        // Get all
        List<Truck> allTrucks = truckService.getAllTrucks();
        System.out.println("All trucks in DB:");
        for (Truck truck1 : allTrucks) {
            System.out.println(truck1);
        }

        // Delete
        truckService.deleteTruck(2);
        System.out.println("Data deleted by ID: 2");

        // Fetch all again
        allTrucks = truckService.getAllTrucks();
        System.out.println("All trucks after operations:");
        for (Truck t : allTrucks) {
            System.out.println(t);
        }
    }
}
