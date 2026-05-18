package com.mycompany.tugas04;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. OBJECT FROM CONSTRUCTOR 1 (Default) ===");
        Motorcycle bike1 = new Motorcycle();
        bike1.createRecord();
        
        System.out.println("\n=== 2. OBJECT FROM CONSTRUCTOR 2 (Partial) ===");
        Motorcycle bike2 = new Motorcycle("Yamaha", "WR155R");
        bike2.id = 2; // Setting ID manually for SQL demonstration
        bike2.createRecord();
        
        System.out.println("\n=== 3. OBJECT FROM CONSTRUCTOR 3 (All Args) ===");
        Motorcycle bike3 = new Motorcycle(3, "Honda", "CRF150L", 150, 35000000.0);
        bike3.createRecord();
        
        // Running other CRUD methods on bike3
        System.out.println(bike3.readRecord()); // READ
        bike3.updateRecord(34000000.0);         // UPDATE
        boolean isDeleted = bike3.deleteRecord(); // DELETE
        System.out.println("Was bike3 deleted? " + isDeleted);

        System.out.println("\n=== 4. OBJECT FROM SUBCLASS (TrailMotorcycle) ===");
        // Instantiating the subclass
        TrailMotorcycle trailBike = new TrailMotorcycle(4, "Kawasaki", "KLX230", 233, 49000000.0, "Long Travel Inverted Fork", true);
        
        // Running inherited methods (CRUD)
        trailBike.createRecord();
        System.out.println(trailBike.readRecord());
        
        // Running subclass specific methods
        trailBike.startMountainTrail();
        System.out.println(trailBike.checkLegality());
    }
}