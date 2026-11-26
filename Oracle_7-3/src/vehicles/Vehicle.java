package vehicles;

public class Vehicle {

    // Static Variable
    public static String MAKE = "Augur";
    public static int numVehicles = 0;

    // Instance Variable
    private String chassisNo;
    private String model;

    // Constructor
    public Vehicle(String model) {
        numVehicles++;
        chassisNo = "ch" + numVehicles;
        this.model = model;

        System.out.println("Vehicle manufactured");
    }

    // Getter dan Setter
    public String getChassisNo() {
        return chassisNo;
    }

    public void setChassisNo(String chassisNo) {
        this.chassisNo = chassisNo;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    // Setter Static MAKE
    public static void setMake(String make) {
        MAKE = make;
    }

    // Nested Static Class
    public static class Engine extends Vehicle {

        private static final String MAKE = "Predicter";
        private static final int CAPACITY = 1600;

        public Engine(String model) {
            super(model);
        }

        public static String getMake() {
            return MAKE;
        }

        public static int getCapacity() {
            return CAPACITY;
        }
    }

    // Method toString
    @Override
    public String toString() {
        return "The vehicle is manufactured by: " + MAKE +
               "\nThe model type is " + model +
               "\nThe chassis number is " + chassisNo +
               "\nThe engine make is " + Engine.getMake() +
               "\nThe engine capacity is " + Engine.getCapacity() + "cc";
    }
}