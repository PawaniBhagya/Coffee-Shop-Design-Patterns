# Coffee Shop Ordering System (CLI)

A Java-based Command Line Interface (CLI) application developed to demonstrate the practical application of **Object-Oriented Design Patterns** and **SOLID Principles**.

---

## 🚀 Key Features
* **Dynamic Menu:** Customize drinks at runtime using the Decorator pattern.
* **Flexible Payments:** Swap between Cash and Card payments using the Strategy pattern.
* **Localized Pricing:** All costs are calculated in Sri Lankan Rupees (Rs).
* **Decoupled Architecture:** Follows the Open/Closed Principle for easy extensibility.

## 🛠️ Design Patterns Implemented
1. **Creational: Factory Method** – Manages the instantiation of base beverages.
2. **Structural: Decorator Pattern** – Wraps beverages with additional features (Milk, Sugar).
3. **Behavioral: Strategy Pattern** – Encapsulates payment algorithms (Card, Cash).



## 💻 How to Run
1. Ensure you have **JDK 23** (or later) installed.
2. Open your terminal in the project directory.
3. Compile the application:
   ```bash
   javac CoffeeShopApp.java
4. Run the application:
   ```bash
   java CoffeeShopApp

## 📝 Example Output
Welcome to the Pattern Coffee Shop!

Current Order: Coffee - Rs500.0

Add Milk? (y/n): y

Add Sugar? (y/n): y


Final Order: Coffee, Milk, Sugar

Total Cost: Rs750.0

Pay by (1) Card or (2) Cash? 1

Paid Rs750.0 using Credit Card.

