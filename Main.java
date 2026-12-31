public class Main {
    public static void main(String[] args) {
        // Create drivers
        Driver driver1 = new Driver("Aidar Bekov", "KZ123456");
        Driver driver2 = new Driver("Dana Omarova", "KZ654321");

        // Create vehicles
        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("Volvo", 2018, 18.5, 3);
        Car carWithoutDriver = new Car("Kia", 2022, 4, "Diesel");

        // Assign drivers: driver1 is shared by two vehicles
        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);

        // Store all vehicles in one array
        Vehicle[] vehicles = {car, motorcycle, truck, carWithoutDriver};

        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.displayDriver();
            vehicle.stopEngine();
            System.out.println("--------------------");
        }
    }
}