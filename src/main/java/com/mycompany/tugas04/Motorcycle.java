package com.mycompany.tugas04;

public class Motorcycle {
    // 5 Attributes
    protected int id;
    protected String brand;
    protected String model;
    protected int engineCapacity;
    protected double price;

    // Constructor 1: Default Constructor (No arguments)
    public Motorcycle() {
        this.id = 0;
        this.brand = "Unknown";
        this.model = "Unknown";
        this.engineCapacity = 0;
        this.price = 0.0;
    }

    // Constructor 2: Constructor with 2 arguments
    public Motorcycle(String brand, String model) {
        this.id = 0; 
        this.brand = brand;
        this.model = model;
        this.engineCapacity = 150; // Default capacity
        this.price = 0.0;
    }

    // Constructor 3: Constructor with all 5 arguments
    public Motorcycle(int id, String brand, String model, int engineCapacity, double price) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.engineCapacity = engineCapacity;
        this.price = price;
    }

    // --- CRUD Methods with SQL simulation ---

    // 1. CREATE: Method WITHOUT return value (void)
    public void createRecord() {
        String sql = "INSERT INTO motorcycles (id, brand, model, engine_capacity, price) VALUES (" 
                     + this.id + ", '" + this.brand + "', '" + this.model + "', " 
                     + this.engineCapacity + ", " + this.price + ");";
        System.out.println("[CREATE] Executing SQL: " + sql);
    }

    // 2. READ: Method WITH return value (String)
    public String readRecord() {
        String sql = "SELECT * FROM motorcycles WHERE id = " + this.id + ";";
        return "[READ] Executing SQL: " + sql;
    }

    // 3. UPDATE: Method WITHOUT return value (void)
    public void updateRecord(double newPrice) {
        this.price = newPrice;
        String sql = "UPDATE motorcycles SET price = " + this.price + " WHERE id = " + this.id + ";";
        System.out.println("[UPDATE] Executing SQL: " + sql);
    }

    // 4. DELETE: Method WITH return value (boolean)
    public boolean deleteRecord() {
        String sql = "DELETE FROM motorcycles WHERE id = " + this.id + ";";
        System.out.println("[DELETE] Executing SQL: " + sql);
        // Returning true to indicate successful deletion
        return true; 
    }
    
    // Getter for model to be used by subclass
    public String getModel() {
        return this.model;
    }
}