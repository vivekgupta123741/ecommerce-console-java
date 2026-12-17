# E-Commerce Console Application

A layered, console-based E-Commerce application built with **Java**, featuring separate **Admin** and **Customer** portals, cart management, authentication, and order processing backed by in-memory Java Collections.

---

## Features

### Admin Portal (`AdminMenu`)
- **Product Management:** Add, view, search, update, and delete products
- **Customer Management:** View all registered customers and search customers by ID
- **Order Tracking:** View all customer orders across the system

### Customer Portal (`CustomerMenu`)
- **Guest & Authenticated Browsing:** View all products, search products, and inspect product details
- **Authentication:** Register a new customer account or log in (`CustomerAuth`)
- **Shopping Cart (`CartService`):** Add products to cart, view cart, update item quantities (with stock validation), and remove items
- **Order Processing (`OrderService`):** Place orders with atomic stock validation and inventory deduction, view order history, and cancel orders
- **Profile Management:** View customer profile and update delivery address

---

## Architecture & Design

The application follows a **4-layer architecture**:

1. **Entry Point (`EcomApp`):** Initializes repositories, services, and sample data (`DataInitializer`), then launches `MainMenu`.
2. **Presentation Layer (`menu/`):** Console UI menus (`MainMenu`, `AdminMenu`, `CustomerMenu`) using `InputUtil` and `UIUtil` for safe input handling and formatted output.
3. **Business Logic Layer (`service/`):** Handles validation, authentication, cart rules, and atomic checkout (`ProductService`, `CustomerService`, `CartService`, `OrderService`, `CustomerAuth`).
4. **Data Layer (`repository/`):** In-memory storage using Java Collections:
   - `CustomerRepository`: `HashMap<Integer, Customer>` for $O(1)$ customer lookups and `HashMap<Integer, List<CartItem>>` for customer carts.
   - `ProductRepository`: `ArrayList<Product>` for dynamic storage and search/filter operations.
   - `OrderRepository`: `ArrayList<Order>` for appending and iterating over orders.

### Custom Exception Handling (`exception/`)
- `CustomerNotFoundException`
- `ProductNotFoundException`
- `InsufficientStockException`
- `InvalidCredentialsException`
- `InvalidOrderException`
- `InvalidQuantityException`

---

## Project Structure

```text
e-commerce/
├── make.txt                              # Architecture and collections design notes
└── src/
    └── com/ecommerce/
        ├── main/
        │   └── EcomApp.java              # Application entry point
        ├── menu/
        │   ├── MainMenu.java             # Top-level menu (Admin / Customer / Exit)
        │   ├── AdminMenu.java            # Admin portal menu
        │   └── CustomerMenu.java         # Customer portal menu
        ├── model/
        │   ├── CartItem.java
        │   ├── Customer.java
        │   ├── Order.java
        │   ├── OrderStatus.java
        │   └── Product.java
        ├── repository/
        │   ├── CustomerRepository.java
        │   ├── OrderRepository.java
        │   └── ProductRepository.java
        ├── service/
        │   ├── CartService.java
        │   ├── CustomerAuth.java
        │   ├── CustomerService.java
        │   ├── OrderService.java
        │   └── ProductService.java
        ├── exception/
        │   ├── CustomerNotFoundException.java
        │   ├── InsufficientStockException.java
        │   ├── InvalidCredentialsException.java
        │   ├── InvalidOrderException.java
        │   ├── InvalidQuantityException.java
        │   └── ProductNotFoundException.java
        └── util/
            ├── DataInitializer.java      # Loads sample products and customers
            ├── InputUtil.java            # Safe Scanner input helpers
            └── UIUtil.java               # Console formatting helpers
```

---

## Prerequisites

- **Java Development Kit (JDK)** installed and configured on `PATH`
- **Eclipse IDE** *(optional, for IDE execution)*

---

## How to Run

### Option 1: Command Line (Windows PowerShell)
From the project root (`e-commerce/`):

```powershell
mkdir out -Force
Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName } | Out-File -Encoding ascii sources.txt
javac -d out "@sources.txt"
Remove-Item sources.txt
java -cp out com.ecommerce.main.EcomApp
```

### Option 2: Command Prompt (`cmd`)
```cmd
mkdir out
dir /s /B src\*.java > sources.txt
javac -d out @sources.txt
del sources.txt
java -cp out com.ecommerce.main.EcomApp
```

### Option 3: Eclipse IDE
1. Open Eclipse -> **File -> Open Projects from File System...**
2. Select the `e-commerce` folder and click **Finish**.
3. Right-click `src/com/ecommerce/main/EcomApp.java` -> **Run As -> Java Application**.

---

## Sample Data (Preloaded on Startup)

Automatically loaded by `DataInitializer`:

- **Products:**
  - `101` — Laptop (Electronics, Dell, `$1200.00`, Stock: `10`)
  - `102` — Smartphone (Electronics, Samsung, `$800.00`, Stock: `20`)
  - `103` — Headphones (Accessories, Sony, `$150.00`, Stock: `50`)
  - `104` — Desk Chair (Furniture, IKEA, `$200.00`, Stock: `15`)
  - `105` — Notebook (Stationery, Moleskine, `$5.00`, Stock: `100`)

- **Customer Accounts:**
  - **Email:** `abhi@user.com` | **Password:** `password`
  - **Email:** `akash@user.com` | **Password:** `password`
