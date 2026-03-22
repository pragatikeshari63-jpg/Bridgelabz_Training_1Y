public class VehicleDashboard {

    public static void main(String[] args) {

        Vehicle car = new Car();
        Vehicle ev = new ElectricCar();

        car.displaySpeed();
        car.displayBattery();

        ev.displaySpeed();
        ev.displayBattery();
    }
}

interface Vehicle {

    void displaySpeed();

    default void displayBattery() {
        System.out.println("Battery info not available");
    }
}

class Car implements Vehicle {

    public void displaySpeed() {
        System.out.println("Car speed: 80 km/h");
    }
}

class ElectricCar implements Vehicle {

    public void displaySpeed() {
        System.out.println("EV speed: 60 km/h");
    }

    public void displayBattery() {
        System.out.println("Battery: 75%");
    }
}