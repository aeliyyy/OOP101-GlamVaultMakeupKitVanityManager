import java.time.LocalDate;

public abstract class Product {
    private String name;
    private String brand;
    private double price;
    private LocalDate dateOpened;

    //These are my constructors for Product.
    public Product(String name, String brand, double price, LocalDate dateOpened) {
        setName(name);
        setBrand(brand);
        setPrice(price);
        setDateOpened(dateOpened);
    }
    
    //These are my getters.
    public String getName() {
        return this.name;
    }

    public String getBrand() {
        return this.brand;
    }

    public double getPrice() {
        return this.price;
    }

    public LocalDate getDateOpened() {
        return this.dateOpened;
    }

    //These are my setters.
    public void setName(String name) {
        this.name = name;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setPrice(double price) {
        //This is validation so that the price cannot be set to negative.
        if (price < 0) {
            throw new IllegalArgumentException("Please enter a valid price!");
        }

        this.price = price;

        }

    public void setDateOpened(LocalDate dateOpened) {
        //This is validation so that the date cannot be in the future.
        if (dateOpened == null || dateOpened.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Please enter a valid date!");
        }

        this.dateOpened = dateOpened;
    }

    //Abstract method so that child classes can modify own implementation
    public abstract void displayInfo();

    //Abstract method for shelf life.
    public abstract int getShelfLifeMonths();

    //Method for calculating the expiry date of each product.
    public LocalDate getExpiryDate() {
        return getDateOpened().plusMonths(getShelfLifeMonths());
    }

    //This is to check if the product is expired.
    public boolean isExpired() {
        LocalDate today = LocalDate.now();

        if (getExpiryDate().isBefore(today)) {
            return true;
        } else {
            return false;
        }

    }

    //This is where we will create the status of each product.
    public String getStatus() {
        if (isExpired()) {
            return "Expired";
        } else if (!getExpiryDate().isAfter(LocalDate.now().plusDays(30))) {
            return  "Expiring Soon";
        } else {
            return "Good";
        }
    }

    public String getExpiryWarning() {
        if (getStatus().equals("Expired")) {
            return "This product has expired!";
        } else if (getStatus().equals("Expiring Soon")) {
            return "This product is expiring soon but still good for use!";
        } else {
            return "This product is good for use!";
        }
    }

    //Converts each product to csv file
    public abstract String toCsvString();

}
