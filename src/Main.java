
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        //owner name
        System.out.println("========================================");
        System.out.println("             <3 GLAM VAULT <3");
        System.out.println("       MAKEUP KIT & VANITY MANAGER");
        System.out.println("========================================");

        System.out.print("Enter vanity owner's name: ");
        String ownerName = input.nextLine();

        //create a new vanity object
        Vanity vanity = new Vanity(ownerName, "products.csv");

        //loadsaved products
        vanity.loadFromFile();

        int choice;

        do {
            System.out.println("\n========================================");
            System.out.println("             <3 GLAM VAULT <3");
            System.out.println("       MAKEUP KIT & VANITY MANAGER");
            System.out.println("========================================");

            System.out.println("Owner: " + vanity.getOwnerName());
            System.out.println("----------------------------------------");

            System.out.println("[1] <3 Add Product");
            System.out.println("[2] <3 View Products");
            System.out.println("[3] <3 Search Product");
            System.out.println("[4] <3 Remove Product");
            System.out.println("[5] <3 Check Product Expiry");
            System.out.println("[6] <3 View Spending Summary");
            System.out.println("[7] <3 Save Products");
            System.out.println("[8] <3 Exit");

            System.out.println("----------------------------------------");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(input.nextLine());

                System.out.println();

                switch (choice) {

                    case 1:
                        addProduct(vanity, input);
                        break;

                    case 2:
                        System.out.println("========================================");
                        System.out.println("            <3 VIEW PRODUCTS <3");
                        System.out.println("========================================");

                        vanity.viewProducts();
                        break;

                    case 3:
                        System.out.println("========================================");
                        System.out.println("            <3 SEARCH PRODUCT <3");
                        System.out.println("========================================");

                        System.out.print("Enter product name: ");
                        String searchName = input.nextLine();

                        Product foundProduct = vanity.searchProduct(searchName);

                        if (foundProduct != null) {
                            foundProduct.displayInfo();
                            System.out.println("Status: " + foundProduct.getStatus());
                        } else {
                            System.out.println("Product not found.");
                        }
                        break;

                    case 4:
                        System.out.println("========================================");
                        System.out.println("           <3 REMOVE PRODUCT <3");
                        System.out.println("========================================");

                        System.out.print("Enter product name: ");
                        String removeName = input.nextLine();

                        Product productToRemove = vanity.searchProduct(removeName);

                        if (productToRemove != null) {
                            vanity.removeProduct(productToRemove);
                            vanity.saveToFile();
                            System.out.println("Product successfully removed!");
                        } else {
                            System.out.println("Product not found.");
                        }
                        break;

                    case 5:
                        System.out.println("========================================");
                        System.out.println("        <3 CHECK PRODUCT EXPIRY <3");
                        System.out.println("========================================");

                        vanity.checkExpiry();
                        break;

                    case 6:
                        System.out.println("========================================");
                        System.out.println("          <3 SPENDING SUMMARY <3");
                        System.out.println("========================================");

                        vanity.displaySummary();
                        break;

                    case 7:
                        vanity.saveToFile();
                        System.out.println("Products successfully saved!");
                        break;

                    case 8:
                        vanity.saveToFile();
                        System.out.println("Thank you for using Glam Vault!");
                        System.out.println("Your collection has been saved.");
                        System.out.println("Exiting program...");
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }

            } catch (NumberFormatException e) {
                choice = 0;
                System.out.println("Please enter a valid menu number.");
            }

        } while (choice != 8);

        input.close();
    }

    // adds a new product
    public static void addProduct(Vanity vanity, Scanner input) {

        System.out.println("========================================");
        System.out.println("             <3 ADD PRODUCT <3");
        System.out.println("========================================");

        System.out.println("[1] Lipstick");
        System.out.println("[2] Foundation");
        System.out.println("[3] Powder");
        System.out.println("[4] Blush");
        System.out.println("[5] Eyeshadow");

        System.out.println("----------------------------------------");
        System.out.print("Select product category: ");

        try {
            int productChoice = Integer.parseInt(input.nextLine());

            if (productChoice < 1 || productChoice > 5) {
                System.out.println("Invalid product category.");
                return;
            }

            System.out.println("\n----------------------------------------");

            System.out.print("Enter product name: ");
            String name = input.nextLine();

            System.out.print("Enter brand: ");
            String brand = input.nextLine();

            //validate price
            double price;

            while (true) {
                try {
                    System.out.print("Enter price: ");
                    price = Double.parseDouble(input.nextLine());

                    if (!Double.isFinite(price) || price < 0) {
                        System.out.println("Invalid price. Please enter a valid non-negative price.");
                    } else {
                        break;
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Invalid price. Please enter a number.");
                }
            }

            //validate date opened
            LocalDate dateOpened;

            while (true) {
                try {
                    System.out.print("Enter date opened (YYYY-MM-DD): ");
                    dateOpened = LocalDate.parse(input.nextLine());

                    if (dateOpened.isAfter(LocalDate.now())) {
                        System.out.println("Invalid date. Date opened cannot be in the future. Please try again.");
                    } else {
                        break;
                    }

                } catch (DateTimeParseException e) {
                    System.out.println("Invalid date. Please use YYYY-MM-DD. Please try again.");
                }
            }

            Product newProduct = null;

            switch (productChoice) {

                case 1:
                    System.out.print("Enter finish (Matte/Satin/Glossy): ");
                    String finish = input.nextLine();

                    System.out.print("Enter shade: ");
                    String lipstickShade = input.nextLine();

                    newProduct = new Lipstick(
                        name, brand, price, dateOpened,
                        finish, lipstickShade
                    );
                    break;

                case 2:
                    System.out.print("Enter coverage (Light/Medium/Full): ");
                    String coverage = input.nextLine();

                    System.out.print("Enter shade: ");
                    String foundationShade = input.nextLine();

                    newProduct = new Foundation(
                        name, brand, price, dateOpened,
                        coverage, foundationShade
                    );
                    break;

                case 3:
                    System.out.print("Enter shade: ");
                    String powderShade = input.nextLine();

                    System.out.print("Enter powder type (Pressed/Loose/Setting): ");
                    String powderType = input.nextLine();

                    newProduct = new Powder(
                        name, brand, price, dateOpened,
                        powderShade, powderType
                    );
                    break;

                case 4:
                    System.out.print("Enter formula (Powder/Cream): ");
                    String formula = input.nextLine();

                    System.out.print("Enter shade: ");
                    String blushShade = input.nextLine();

                    newProduct = new Blush(
                        name, brand, price, dateOpened,
                        formula, blushShade
                    );
                    break;

                case 5:
                    System.out.print("Enter variant (Single/Duo/Palette): ");
                    String variant = input.nextLine();

                    System.out.print("Enter texture (Matte/Shimmer/Cream): ");
                    String texture = input.nextLine();

                    newProduct = new Eyeshadow(
                        name, brand, price, dateOpened,
                        variant, texture
                    );
                    break;
            }

            vanity.addProduct(newProduct);
            vanity.saveToFile();

            System.out.println("----------------------------------------");
            System.out.println("Product successfully added!");
            System.out.println("Your collection has been saved.");

        } catch (NumberFormatException e) {
            System.out.println("Invalid price or category number.");

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid product information: " + e.getMessage());
        }
    }
}
