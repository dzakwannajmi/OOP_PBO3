package com.mycompany.tugas04;


import com.mycompany.tugas04.Motorcycle;

public class TrailMotorcycle extends Motorcycle {
    // 2 Additional Attributes
    private String suspensionType;
    private boolean isStreetLegal;

    // Constructor for the subclass
    public TrailMotorcycle(int id, String brand, String model, int engineCapacity, double price, String suspensionType, boolean isStreetLegal) {
        // Calling the parent constructor (Constructor 3)
        super(id, brand, model, engineCapacity, price);
        this.suspensionType = suspensionType;
        this.isStreetLegal = isStreetLegal;
    }

    // 1. Additional Method WITHOUT return value
    public void startMountainTrail() {
        System.out.println("Starting the mountain trail ride with " + getModel() 
                           + " using robust " + this.suspensionType + " suspension.");
    }

    // 2. Additional Method WITH return value
    public String checkLegality() {
        if (this.isStreetLegal) {
            return "Note: This trail bike is street legal. You can ride it directly to the mountain.";
        } else {
            return "Note: This trail bike is NOT street legal. Transport it via pickup truck to the mountain.";
        }
    }
}