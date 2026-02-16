abstract class Vehicle {

    private int price;
    abstract void calculatePremium();
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
}

class Car extends Vehicle
{
    @Override
    void calculatePremium() {
        System.out.println((double)(5*getPrice())/100);
   }
}

class Bike extends Vehicle
{
    @Override
    void calculatePremium() {
        System.out.println((double)(2*getPrice())/100);
   }
}

public class VehicleInsuarance {
public static void main(String[] args) {
    Vehicle v=new Bike();
    v.setPrice(10000);
    v.calculatePremium();

    v=new Car();
    v.setPrice(10000);
    v.calculatePremium();
}    
}
