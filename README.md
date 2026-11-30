# <3 Glam Vault Makeup Kit & Vanity Manager <3

<p align="center">
  **A Java-Based Makeup Inventory and Expiration Management System**
</p>

---

## 1. Project Description

Glam Vault Makeup Kit & Vanity Manager is a Java-based application designed to help users organize and manage their personal makeup collections. It allows users to record makeup products, monitor their expiration dates, search and remove products, and track their total spending.

The system uses Object-Oriented Programming (OOP) concepts and CSV file handling to store and manage product information.

## 2. Problem Being Addressed

Managing a makeup collection can become difficult, especially when users own several products from different brands and categories. It can be challenging to remember product details, opening dates, expiration dates, and purchase prices.

Without a proper organization system, users may forget about products in their collection or overlook products that are approaching their expiration dates.

Glam Vault aims to address these problems by providing a simple system for organizing makeup products and monitoring their expiration status.

## 3. Project Objectives

The project aims to:

- Create a system for organizing and managing makeup products.
- Allow users to add, view, search, and remove products.
- Record important product information, including name, brand, price, and date opened.
- Calculate product expiration dates based on their shelf life.
- Identify products as Good, Expiring Soon, or Expired.
- Track the total spending on makeup products.
- Store and retrieve product information using CSV files.
- Apply Object-Oriented Programming concepts in Java.

## 4. Target Users

The target users of Glam Vault include:

- Makeup enthusiasts who want to organize their collections.
- Individuals who want to monitor their makeup product expiration dates.
- Users who want to keep track of their makeup expenses.
- Students who want to understand and apply Java Object-Oriented Programming concepts.

## 5. Main Features

- **Add Products** - Add makeup products and their corresponding details.
- **View Products** - Display all products stored in the vanity.
- **Search Products** - Find a specific product using its name.
- **Remove Products** - Remove products from the collection.
- **Check Product Expiration** - Calculate and display product expiration dates.
- **Expiration Status** - Identify products as Good, Expiring Soon, or Expired.
- **Spending Summary** - Calculate the total amount spent on makeup products.
- **Save Products** - Store product information in a CSV file.
- **Load Products** - Retrieve previously saved products when the program starts.

### Supported Makeup Categories

- Lipstick
- Foundation
- Powder
- Blush
- Eyeshadow

## 6. Technologies Used

| Technology | Purpose |
|---|---|
| Java | Main programming language |
| Visual Studio Code | Development environment |
| ArrayList | Stores multiple makeup product objects |
| LocalDate | Handles product opening and expiration dates |
| FileWriter | Writes product information into a CSV file |
| FileReader | Reads saved product information |
| BufferedReader | Reads CSV file contents efficiently |
| CSV | Stores product information |
| Git and GitHub | Version control and project repository |

## 7. Team Members and Roles

This is an individual project.

| Team Member | Role and Responsibilities |
|---|---|
| Alisa | Project planning, system design, Java programming, implementation of OOP concepts, testing, and documentation |

## 8. Object-Oriented Programming Concepts Demonstrated

The project demonstrates the following OOP concepts:

- **Encapsulation** - Uses private attributes and public getter and setter methods to control access to product information.
- **Inheritance** - Uses the `Product` parent class as the foundation for specific makeup product classes.
- **Polymorphism** - Allows different makeup product objects to be handled through the common `Product` type.
- **Abstraction** - Uses an abstract `Product` class to define common structures and behaviors for makeup products.
- **Method Overriding** - Allows child classes to provide their own implementations of inherited methods.
- **Constructors** - Initialize objects with their required product information.

## 9. UML Class Diagram

The UML Class Diagram illustrates the structure and relationships between the classes used in Glam Vault. It shows the parent `Product` class and its child classes, as well as the `Vanity` class responsible for managing the makeup collection.

![Glam Vault UML Class Diagram](docs/UML-Diagram.png)

## 10. Project Structure

The project is organized into Java source files, a CSV data file, and a folder containing screenshots and documentation images.

```text
OOP101-GlamVaultMakeupKitVanityManager/
│
├── src/
│   ├── Main.java
│   ├── Vanity.java
│   ├── Product.java
│   ├── Lipstick.java
│   ├── Foundation.java
│   ├── Powder.java
│   ├── Blush.java
│   └── Eyeshadow.java
│
├── screenshots/
│   ├── main-menu.png
│   ├── add.png
│   ├── view.png
│   ├── expiry-warning.png
│   ├── spending-summary.png
│   └── uml-diagram.png
│
├── products.csv
└── README.md
```

### File Descriptions

| File or Folder | Description |
|---|---|
| `src/` | Contains all Java source files. |
| `Main.java` | Handles the main program flow and user interaction. |
| `Vanity.java` | Manages the makeup collection and CSV file operations. |
| `Product.java` | Abstract parent class containing common product attributes and methods. |
| `Lipstick.java` | Represents lipstick products. |
| `Foundation.java` | Represents foundation products. |
| `Powder.java` | Represents powder products. |
| `Blush.java` | Represents blush products. |
| `Eyeshadow.java` | Represents eyeshadow products. |
| `screenshots/` | Contains program screenshots and the UML class diagram. |
| `products.csv` | Stores saved makeup product information. |
| `README.md` | Contains the project's documentation. |

## 11. Instructions for Running the Program

### Prerequisites

- Java Development Kit (JDK) installed.
- Visual Studio Code or another Java-compatible IDE.
- The Glam Vault project files.

### Steps

1. Clone or download the project repository from GitHub.

   [Glam Vault GitHub Repository](https://github.com/aeliyyy/OOP101-GlamVaultMakeupKitVanityManager)

2. Open the project folder in Visual Studio Code.

3. Open the terminal in the project directory.

4. Compile the Java source files using:

   ```bash
   javac -encoding UTF-8 -d out src/*.java
   ```

5. Run the program using:

   ```bash
   java -cp out Main
   ```

6. Follow the instructions displayed in the console menu.

## 12. Sample Screenshots

### Main Menu

![Main Menu](screenshots/main-menu.png)

### Adding a Makeup Product

![Adding Product](screenshots/add.png)

### Viewing Makeup Products

![View Products](screenshots/view.png)

### Product Expiration Status

![Expiration Status](screenshots/expiry-warning.png)

### Spending Summary

![Spending Summary](screenshots/spending-summary.png)

## 13. Known Limitations

- The application currently uses a console-based interface.
- Product information is stored locally using a CSV file.
- Product expiration dates depend on predefined shelf-life values.
- The application is designed for a single user's makeup collection.
- The system does not currently support product images or barcode scanning.

## 14. Future Improvements

Possible improvements for future versions include:

- Developing a graphical user interface (GUI).
- Adding an option to edit existing product information.
- Adding sorting and filtering options.
- Implementing product images and barcode scanning.
- Adding notifications for products approaching their expiration dates.
- Using a database for more advanced data storage.
- Supporting multiple user accounts.

## 15. Project Contributors

**Alisa Gabriel P. Barlis**

Developer and creator of Glam Vault Makeup Kit & Vanity Manager.

GitHub Repository: [OOP101-GlamVaultMakeupKitVanityManager](https://github.com/aeliyyy/OOP101-GlamVaultMakeupKitVanityManager)

---

<p align="center">
  <b><3 Glam Vault Makeup Kit & Vanity Manager <3</b><br>
  Developed using Java and Object-Oriented Programming.
</p>
