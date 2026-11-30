import java.time.LocalDate;

public class Powder extends Product {
    private String shade;
    private String powderType;

    //constructors
    public Powder(String name, String brand, double price, LocalDate dateOpened, String shade, String powderType) {
        super(name, brand, price, dateOpened);
        setPowderType(powderType);
        setShade(shade);
    }

    //getters for powder
    public String getPowderType() {
        return this.powderType;
    }

    public String getShade() {
        return this.shade;
    }

    //setters for powder
    public void setPowderType(String powderType) {
        //validation for powder type
         if (powderType != null && 
            (powderType.equalsIgnoreCase("Pressed") ||
            powderType.equalsIgnoreCase("Loose")||
            powderType.equalsIgnoreCase("Setting"))) {

                this.powderType = powderType;
            } else {
                throw new IllegalArgumentException("Please enter a valid powder type!");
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
        return 24;
    }

    @Override
    public void displayInfo() {
        System.out.println("Name: " + getName());
        System.out.println("Brand: " + getBrand());
        System.out.println("Price: " + getPrice());
        System.out.println("Date opened: " + getDateOpened());
        System.out.println("Powder Type: " + getPowderType());
        System.out.println("Shade: " + getShade());
        System.out.println("Expiry date: " + getExpiryDate());
    }

    @Override 
    //own implementation of expiry warning
    public String getExpiryWarning() {
        if (getStatus().equals("Expired")) {
            return "This powder has expired and may cause contamination of brushes and sponges!";
        } else if (getStatus().equals("Expiring Soon")) {
            return "This powder is expiring soon and may cause contamination of brushes and sponges!";
        } else {
            return "This powder is good for use!";
        }
    }

     @Override 
    //csv formatting for powder
    public String toCsvString() {
        return "Powder," +
                getName() + "," +
                getBrand() + "," +
                getPrice() + "," +
                getDateOpened() + "," +
                getPowderType() + "," +
                getShade();
    }

}
