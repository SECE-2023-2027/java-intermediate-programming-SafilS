public class Product {
//    productId (String), productName (String), price (double), and stockQuantity
    private  int id;
    private String name;
    private double price;
    private int quantity;

    public Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        setPrice(price);
        setQuantity(quantity);
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
        if(this.price < 0){
            price = 0;
        }
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
        if(this.quantity < 0){
            quantity = 0;
        }
    }

    public void applyDiscount(double discount) {
        double finalPrice = price * (discount / 100);
        this.price = this.price - finalPrice;
        if (this.price < 0) {
            this.price = 0;
        }
    }
}
