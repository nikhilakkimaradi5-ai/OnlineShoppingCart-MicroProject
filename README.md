# Online Shopping Cart — OOP with Java (1BCS302)

**Assigned statement:** 70 — Online Shopping Cart  
**Difficulty:** Advanced

## Team details
- Student 1: Nikhil Suvarnappa Akkimaradi — USN: S068 (verify the USN format with your college list)
- Student 2: [Friend's full name] — USN: [USN]
- GitHub usernames: [add usernames]

## Problem statement
Build a console-based online shopping cart. Different product categories calculate prices through method overriding. Products that support offers implement the `Discountable` interface. Customers can add products to a cart, view discounts and totals, and checkout. Custom exceptions handle invalid quantities, insufficient stock and payment errors.

## OOP concepts and where they appear
| Concept | Where it appears |
|---|---|
| Interface | `Discountable.java` |
| Inheritance | `Electronics` and `Clothing` extend `Product` |
| Method overriding | Both product classes override `getPrice()` and `getCategory()` |
| Runtime polymorphism | `ArrayList<Product>` stores different product types |
| Collections of objects | `ArrayList<Product>` and `ArrayList<CartItem>` |
| Exception handling | `StockException`, `PaymentException`, try-catch in `Main` |
| Encapsulation | Private fields in `Product`, `CartItem`, and `ShoppingCart` |

## Requirements
- Java JDK 8 or later
- VS Code with Java Extension Pack, or any Java IDE

## Compile and run
Open a terminal in the project folder:

```bash
javac src/*.java
java -cp src Main
```

On Windows, these commands work in Command Prompt or PowerShell if `javac` and `java` are on PATH.

## Sample product data
- Headphones — Electronics — base price Rs. 2000 — stock 5
- Keyboard — Electronics — base price Rs. 1500 — stock 4
- T-Shirt — Clothing — base price Rs. 800 — stock 10
- Jeans — Clothing — base price Rs. 1800 — stock 6

Electronics adds a 5% handling charge and gets a 10% discount. Clothing has no extra charge and gets a 15% discount. These are demonstration rules chosen for this project.

## GitHub submission
Create a **public** repository named `oopj-microproject-<teamnumber>`. Add your teammate and instructor as collaborators as required by your PDF. Keep the folder structure:
- `src/` — Java source files
- `output/` — screenshots or console output
- `report/` — project report PDF

Both team members should make meaningful commits from their own GitHub accounts. Do not upload only one final commit.
