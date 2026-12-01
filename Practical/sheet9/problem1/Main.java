
public class Main {

    public static void inspectVehicle(Vehicle v) {
        System.out.println(v.getSpecs());

        if (v instanceof Car) {
            Car c = (Car) v;
            System.out.println("Number of Doors: " + c.getNumDoors());
        }
        else if (v instanceof Bicycle) {
            Bicycle b = (Bicycle) v;
            System.out.println("Has Basket: " + b.isHasBasket());
        }
        else {
            System.out.println("Unknown Vehicle Type");
        }
    }

    public static void main(String[] args) {

        Car car1 = new Car("BMW", 4);
        Car car2 = new Car("BMW", 4);

        Bicycle bicycle = new Bicycle("Giant", true);

        inspectVehicle(car1);
        inspectVehicle(bicycle);

        System.out.println("Using == : " + (car1 == car2));
        System.out.println("Using equals(): " + car1.equals(car2));
    }
}
