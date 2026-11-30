import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Vanity {
    private String ownerName;
    private ArrayList<Product> products;
    private String fileName;

    //constructor
    public Vanity(String ownerName, String fileName) {
        this.ownerName = ownerName;
        this.fileName = fileName;
        this.products = new ArrayList<>();
    }

    //getters
    public String getOwnerName() {
        return this.ownerName;
    }

    public String getFileName() {
        return this.fileName;
    }

    //adds a product to the collection
    public void addProduct(Product product) {
        products.add(product);
    }

    //removes product
    public boolean removeProduct(Product product) {
        return products.remove(product);
    }

    //views product
    public void viewProducts() {
        if (products.isEmpty()) {
            System.out.println("Your collection is empty.");
        } else {
            for (Product product : products) {
                product.displayInfo();
                System.out.println("Status: " + product.getStatus());
                System.out.println("------------------------");
            }
        }
    }

    //searches a product
    public Product searchProduct(String name) {
        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(name)) {
                return product;
            }
        }

        return null;
    }

    //expiry checker
    public void checkExpiry() {
        if(products.isEmpty()) {
            System.out.println("There are no products to check.");
        } else {
            for (Product product : products) {
                System.out.println("Product: " + product.getName());
                System.out.println("Expiry Date: " + product.getExpiryDate());
                System.out.println("Status: " + product.getStatus());
                System.out.println("Warning: " + product.getExpiryWarning());
                System.out.println("------------------------");
            }
        }
    }

    //display spending summary
    public void displaySummary() {

        if (products.isEmpty()) {
            System.out.println("Your collection is empty.");
            return;
        }

        double totalSpent = 0;

        double lipstickTotal = 0;
        double foundationTotal = 0;
        double powderTotal = 0;
        double blushTotal = 0;
        double eyeshadowTotal = 0;

        for (Product product : products) {
            totalSpent = totalSpent + product.getPrice();

            if (product instanceof Lipstick) {
                lipstickTotal = lipstickTotal + product.getPrice();
            } else if (product instanceof Foundation) {
                foundationTotal = foundationTotal + product.getPrice();
            } else if (product instanceof Powder) {
                powderTotal = powderTotal + product.getPrice();
            } else if (product instanceof Blush) {
                blushTotal = blushTotal + product.getPrice();
            } else if (product instanceof Eyeshadow) {
                eyeshadowTotal = eyeshadowTotal + product.getPrice();
            }
        }

        System.out.println("Total products: " + products.size());
        System.out.println("Total spent: ₱" + totalSpent);
        System.out.println("\nSpending by Category:");
        System.out.println("Lipstick: ₱" + lipstickTotal);
        System.out.println("Foundation: ₱" + foundationTotal);
        System.out.println("Powder: ₱" + powderTotal);
        System.out.println("Blush: ₱" + blushTotal);
        System.out.println("Eyeshadow: ₱" + eyeshadowTotal);
    }

    //saves products in csv
    public void saveToFile() {
        try (FileWriter w = new FileWriter(fileName)) {
            for (Product product : products) {
                w.write(product.toCsvString() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error saving products. " + e.getMessage());
        }
    }

    //loads products from csv
    public void loadFromFile() {
        File f = new File(fileName);

        if (f.exists()) {
            System.out.println("File found.");

            try (BufferedReader r = new BufferedReader(new FileReader(f))) {
                String line;

                while((line = r.readLine()) != null) {
                    String[] data = line.split(",");

                    //validation
                     if (data.length != 7) {
                        System.out.println("Skipping invalid product data.");
                        continue;
                    }

                    double price;
                    LocalDate dateOpened;

                    try {
                        price = Double.parseDouble(data[3]);
                        dateOpened = LocalDate.parse(data[4]);

                    } catch (NumberFormatException | DateTimeParseException e) {
                        System.out.println("Skipping product with invalid price or date.");
                        continue;
                    }

                    try {
                        if (data[0].equals("Lipstick")) {
                            Lipstick lipstick = new Lipstick(
                                data[1],
                                data[2],
                                price,
                                dateOpened,
                                data[5],
                                data[6]
                            );

                            products.add(lipstick);

                        } else if (data[0].equals("Foundation")) {
                            Foundation foundation = new Foundation(
                                data[1],
                                data[2],
                                price,
                                dateOpened,
                                data[5],
                                data[6]
                            );

                            products.add(foundation);

                        } else if (data[0].equals("Powder")) {
                            Powder powder = new Powder(
                                data[1],
                                data[2],
                                price,
                                dateOpened,
                                data[6],
                                data[5]
                            );

                            products.add(powder);

                        } else if (data[0].equals("Blush")) {
                            Blush blush = new Blush(
                                data[1],
                                data[2],
                                price,
                                dateOpened,
                                data[5],
                                data[6]
                            );

                            products.add(blush);

                        } else if (data[0].equals("Eyeshadow")) {
                            Eyeshadow eyeshadow = new Eyeshadow(
                                data[1],
                                data[2],
                                price,
                                dateOpened,
                                data[5],
                                data[6]
                            );

                            products.add(eyeshadow);
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println("Skipping product with invalid information.");
                    }
                }

            } catch (IOException e) {
                System.out.println("Error loading products. " + e.getMessage());
            }

        } else {
            System.out.println("No saved products found.");
        }
    }
}