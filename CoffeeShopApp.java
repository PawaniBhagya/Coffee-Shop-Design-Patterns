import java.util.Scanner;

// --- 1. BEHAVIORAL: STRATEGY PATTERN (Payment) ---
interface PaymentStrategy {
    void pay(double amount);
}

class CardPayment implements PaymentStrategy {
    public void pay(double amount) { System.out.println("Paid Rs" + amount + " using Credit Card."); }
}

class CashPayment implements PaymentStrategy {
    public void pay(double amount) { System.out.println("Paid Rs" + amount + " using Cash."); }
}

// --- 2. STRUCTURAL: DECORATOR PATTERN (Toppings) ---
interface Beverage {
    String getDescription();
    double getCost();
}

class PlainCoffee implements Beverage {
    public String getDescription() { return "Coffee"; }
    public double getCost() { return 500.00; }
}

abstract class CoffeeDecorator implements Beverage {
    protected Beverage tempBeverage;
    public CoffeeDecorator(Beverage newBeverage) { tempBeverage = newBeverage; }
}

class Milk extends CoffeeDecorator {
    public Milk(Beverage newBeverage) { super(newBeverage); }
    public String getDescription() { return tempBeverage.getDescription() + ", Milk"; }
    public double getCost() { return tempBeverage.getCost() + 150; }
}

class Sugar extends CoffeeDecorator {
    public Sugar(Beverage newBeverage) { super(newBeverage); }
    public String getDescription() { return tempBeverage.getDescription() + ", Sugar"; }
    public double getCost() { return tempBeverage.getCost() + 100; }
}

// --- 3. CREATIONAL: FACTORY METHOD (Initial Creation) ---
class BeverageFactory {
    public static Beverage createBeverage(String type) {
        if (type.equalsIgnoreCase("Plain")) return new PlainCoffee();
        return new PlainCoffee(); // Default
    }
}

// --- MAIN APPLICATION (CLI) ---
public class CoffeeShopApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Step 1: Create base coffee via Factory
        Beverage myOrder = BeverageFactory.createBeverage("Plain");

        // Step 2: Add toppings via Decorators
        System.out.println("Welcome to the Pattern Coffee Shop!");
        System.out.println("Current Order: " + myOrder.getDescription() + " - Rs" + myOrder.getCost());
        
        System.out.print("Add Milk? (y/n): ");
        if (scanner.next().equalsIgnoreCase("y")) myOrder = new Milk(myOrder);
        
        System.out.print("Add Sugar? (y/n): ");
        if (scanner.next().equalsIgnoreCase("y")) myOrder = new Sugar(myOrder);

        // Final Order Summary
        System.out.println("\nFinal Order: " + myOrder.getDescription());
        double total = myOrder.getCost();
        System.out.println("Total Cost: Rs" + total);

        // Step 3: Choose Payment via Strategy
        System.out.print("Pay by (1) Card or (2) Cash? ");
        int choice = scanner.nextInt();
        PaymentStrategy payment = (choice == 1) ? new CardPayment() : new CashPayment();
        payment.pay(total);
        
        scanner.close();
    }
}