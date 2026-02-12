package assignment5_vehicles;

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle vehicle = new Vehicle();
        Vehicle car = new Car();
        Vehicle bike = new Bike();

        vehicle.start();
        car.start();
        bike.start();
    }
}
