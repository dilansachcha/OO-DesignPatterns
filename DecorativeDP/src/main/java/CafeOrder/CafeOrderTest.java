package CafeOrder;

// Component Interface
interface Beverage {
    double cost();
    String description();
}

// Concrete Components
class Coffee implements Beverage {
    public double cost() { return 100; } // base price
    public String description() { return "Coffee"; }
}

class Tea implements Beverage {
    public double cost() { return 80; }
    public String description() { return "Tea"; }
}

// Abstract Decorator
abstract class BeverageDecorator implements Beverage {
    protected Beverage beverage;

    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }
}

// Concrete Decorators
class MilkDecorator extends BeverageDecorator {
    public MilkDecorator(Beverage beverage) { super(beverage); }
    @Override
    public double cost() { return beverage.cost() + 20; }
    @Override
    public String description() { return beverage.description() + ", Milk"; }
}

class SugarDecorator extends BeverageDecorator {
    public SugarDecorator(Beverage beverage) { super(beverage); }
    @Override
    public double cost() { return beverage.cost() + 10; }
    @Override
    public String description() { return beverage.description() + ", Sugar"; }
}

// Test Class
public class CafeOrderTest {
    public static void main(String[] args) {
        // Customer orders Coffee with Milk and Sugar
        Beverage order = new Coffee();
        order = new MilkDecorator(order);
        order = new SugarDecorator(order);

        System.out.println("Order: " + order.description());
        System.out.println("Total Cost: Rs. " + order.cost());

        // Another order: Tea with Sugar
        Beverage order2 = new Tea();
        order2 = new SugarDecorator(order2);

        System.out.println("\nOrder: " + order2.description());
        System.out.println("Total Cost: Rs. " + order2.cost());
    }
}

