
public class Car extends Vehicle {
    int numDoors;

    public Car(String brand, int numDoors) {
        super(brand);
        this.numDoors = numDoors;
    }

    @Override
    public String getSpecs() {
        return super.getSpecs() + ", Doors: " + numDoors;
    }

    public int getNumDoors() {
        return numDoors;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (!(o instanceof Car))
            return false;

        Car c = (Car) o;

        return brand.equals(c.brand) &&
               numDoors == c.numDoors;
    }
}
