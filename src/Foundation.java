import java.time.LocalDate;

public class Foundation extends Product {
    private String coverage;
    private String shade;
    
    public Foundation(String name, String brand, double price, LocalDate dateOpened, String coverage, String shade) {
        super(name, brand, price, dateOpened);
        setCoverage(coverage);
        setShade(shade);
    }

    //getters for foundation
    public String getCoverage() {
        return this.coverage;
    }

    public String getShade() {
        return this.shade;
    }

    //setters for foundation
    public void setCoverage(String coverage) {
        //validation for coverage type
        if (coverage != null && 
            (coverage.equalsIgnoreCase("Light") ||
            coverage.equalsIgnoreCase("Medium") ||
            coverage.equalsIgnoreCase("Full"))) {
                this.coverage = coverage;
            } else {
                throw new IllegalArgumentException("Please enter a valid coverage type.");
            }

    }

    public void setShade(String shade) {
        //validation for shade
        if (shade != null && !shade.isBlank()) {
            this.shade = shade;
        } else {
            throw new IllegalArgumentException("Please enter a valid shade!");
        }
    }

    @Override 
    public int getShelfLifeMonths() {
        return 12;
    }

    @Override 
    //own implementation of display info for foundation
    public void displayInfo() {
        System.out.println("Name: " + getName());
        System.out.println("Brand: " + getBrand());
        System.out.println("Price: " + getPrice());
        System.out.println("Date opened: " + getDateOpened());
        System.out.println("Coverage: " + getCoverage());
        System.out.println("Shade: " + getShade());
        System.out.println("Expiry date: " + getExpiryDate());

    }

    @Override 
    //own implementation of expiry warning
    public String getExpiryWarning() {
        if (getStatus().equals("Expired")) {
            return "This foundation has expired and may cause breakouts!";
        } else if (getStatus().equals("Expiring Soon")) {
            return "This foundation is expiring soon and may cause breakouts!";
        } else {
            return "This foundation is good for use!";
        }
    }

     @Override 
    //csv formatting for foundation
    public String toCsvString() {
        return "Foundation," +
                getName() + "," +
                getBrand() + "," +
                getPrice() + "," +
                getDateOpened() + "," +
                getCoverage() + "," +
                getShade();
    }
}
