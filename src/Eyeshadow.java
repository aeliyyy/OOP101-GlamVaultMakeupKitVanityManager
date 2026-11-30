import java.time.LocalDate;

public class Eyeshadow extends Product {
    private String variant;
    private String texture;

    public Eyeshadow(String name, String brand, double price, LocalDate dateOpened, String variant, String texture) {
        super(name, brand, price, dateOpened);
        setVariant(variant);
        setTexture(texture);
    }

    //getters for eyeshadow
    public String getTexture() {
        return this.texture;
    }

    public String getVariant() {
        return this.variant;
    }

    //setters for eyeshadow
    public void setTexture(String texture) {
        //validation
        if (texture != null && 
            (texture.equalsIgnoreCase("Matte") ||
            texture.equalsIgnoreCase("Shimmer")||
            texture.equalsIgnoreCase("Cream"))) {

                this.texture = texture;
            } else {
                throw new IllegalArgumentException("Please enter a valid Eyeshadow texture!");
            }
    }

    public void setVariant(String variant) {
        if (variant != null && 
            (variant.equalsIgnoreCase("Single") ||
            variant.equalsIgnoreCase("Duo")||
            variant.equalsIgnoreCase("Palette"))) {

                this.variant = variant;
            } else {
                throw new IllegalArgumentException("Please enter a valid Eyeshadow variant!");
            }
    }

    @Override 
    public int getShelfLifeMonths() {
        return 24;
    }

     @Override 
    //own implementation of display info for eyeshadow
    public void displayInfo() {
        System.out.println("Name: " + getName());
        System.out.println("Brand: " + getBrand());
        System.out.println("Price: " + getPrice());
        System.out.println("Date opened: " + getDateOpened());
        System.out.println("Texture: " + getTexture());
        System.out.println("Variant: " + getVariant());
        System.out.println("Expiry date: " + getExpiryDate());
    }

    @Override 
    //own implementation of expiry warning
    public String getExpiryWarning() {
        if (getStatus().equals("Expired")) {
            return "This eyeshadow has expired and may cause eye irritation or contamination from unclean applicators";
        } else if (getStatus().equals("Expiring Soon")) {
            return "This eyeshadow is expiring soon and may cause eye irritation or contamination from unclean applicators!";
        } else {
            return "This eyeshadow is good for use!";
        }
    }

    @Override 
    //csv formatting for eyeshadow
    public String toCsvString() {
        return "Eyeshadow," +
                getName() + "," +
                getBrand() + "," +
                getPrice() + "," +
                getDateOpened() + "," +
                getVariant() + "," +
                getTexture();
    }

}
