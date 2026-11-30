import java.time.LocalDate;

public class Lipstick extends Product {
    private String finish;
    private String shade;

    public Lipstick(String name, String brand, double price, LocalDate dateOpened, String finish, String shade) {
        super(name, brand, price, dateOpened);
        setFinish(finish);
        setShade(shade);
    }

    //getters for Lipstick
    public String getFinish() {
        return this.finish;
    }

    public String getShade() {
        return this.shade;
    }

    //setters for Lipstick
    public void setFinish(String finish) {
         //Validation for finish. It has to only accept these 3.
        if (finish != null && 
            (finish.equalsIgnoreCase("Matte") ||
            finish.equalsIgnoreCase("Satin")||
            finish.equalsIgnoreCase("Glossy"))) {

                this.finish = finish;
            } else {
                throw new IllegalArgumentException("Please enter a valid Lipstick Finish!");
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
    //own implementation 24 months of shelf life for Lipstick 
    public int getShelfLifeMonths() {
        return 24;
    }

    @Override 
    //own implementation of display info for Lipstick
    public void displayInfo() {
        System.out.println("Name: " + getName());
        System.out.println("Brand: " + getBrand());
        System.out.println("Price: " + getPrice());
        System.out.println("Date opened: " + getDateOpened());
        System.out.println("Finish: " + getFinish());
        System.out.println("Shade: " + getShade());
        System.out.println("Expiry date: " + getExpiryDate());

    }
    
    @Override 
    //own implementation of expiry warning
    public String getExpiryWarning() {
        if (getStatus().equals("Expired")) {
            return "This lipstick has expired and may cause dry lips!";
        } else if (getStatus().equals("Expiring Soon")) {
            return "This lipstick is expiring soon and may cause dry lips!";
        } else {
            return "This lipstick is good for use!";
        }
    }

    @Override 
    //csv formatting for lipstick
    public String toCsvString() {
        return "Lipstick," +
                getName() + "," +
                getBrand() + "," +
                getPrice() + "," +
                getDateOpened() + "," +
                getFinish() + "," +
                getShade();
    }

}
