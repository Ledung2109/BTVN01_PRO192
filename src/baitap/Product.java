package baitap;

public class Product {
    private String id;
    private String name;
    private double price;
    private double discount;
    
    public Product(String id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }    
        public double getFinalPrice() {
        return price - (price * discount / 100);
        }
        
        public static void storeInfo() {
        System.out.println("Cửa hàng FunnyCode – FPT University");
        }
        
        public String getId() {
        return id;
        }
        
        public String getName() {
        return name;
        }    
        
        public double getPrice() {
        return price;
    }
        public double getDiscount() {
        return discount;
}

}