import java.time.LocalDate;

public class Blush extends Product {
    private String formula;
    private String shade;

    public Blush(String name, String brand, double price, LocalDate dateOpened, String formula, String shade) {
        super(name, brand, price, dateOpened);
        setFormula(formula);
        setShade(shade);
    }

    //getters for blush
    public String getFormula() {
        return this.formula;
    }

    public String getShade() {
        return this.shade;
    }

    //setters for blush
    public void setFormula(String formula) {
        //validation
        if (formula != null &&
            (formula.equalsIgnoreCase("Powder") ||
            formula.equalsIgnoreCase("Cream"))) {
                this.formula = formula;
            } else {
                throw new IllegalArgumentException("Please enter a valid formula!");
            }
    }

    public void setShade(String shade) {
         //Validation for shade
        if (shade != null && !shade.isBlank()) {
            this.shade = shade;
        } else {
            throw new IllegalArgumentException("Please enter a valid shade!");
        }
    }

    @Override
    //own implementation of shelf life for blush 
    public int getShelfLifeMonths() {
        if (getFormula().equalsIgnoreCase("Cream")) {
            return 12;
        } else {
            return 24;
        }
    }

    @Override 
    //own implementation of display info for blush
    public void displayInfo() {
        System.out.println("Name: " + getName());
        System.out.println("Brand: " + getBrand());
        System.out.println("Price: " + getPrice());
        System.out.println("Date opened: " + getDateOpened());
        System.out.println("Formula: " + getFormula());
        System.out.println("Shade: " + getShade());
        System.out.println("Expiry date: " + getExpiryDate());
    }

     @Override 
    //own implementation of expiry warning
    public String getExpiryWarning() {
        if (getStatus().equals("Expired")) {
            return "This blush has expired and may be contaminated with bacteria from fingers and sponges!";
        } else if (getStatus().equals("Expiring Soon")) {
            return "This blush is expiring soon and may be contaminated with bacteria from fingers and sponges!";
        } else {
            return "This blush is good for use!";
        }
    }

    @Override 
    //csv formatting for blush
    public String toCsvString() {
        return "Blush," +
                getName() + "," +
                getBrand() + "," +
                getPrice() + "," +
                getDateOpened() + "," +
                getFormula() + "," +
                getShade();
    }
}
