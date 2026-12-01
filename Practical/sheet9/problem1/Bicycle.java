
public class Bicycle extends Vehicle {
    boolean hasBasket;

    public Bicycle(String brand, boolean hasBasket) {
        super(brand);
        this.hasBasket = hasBasket;
    }

    public boolean isHasBasket() {
        return hasBasket;
    }

    @Override
    public String getSpecs() {
        return super.getSpecs() + ", Has Basket: " + hasBasket;
    }
}
