package Level2;

public class Product {
    String productName;
    double productPrice;
    
    void setProductDetails(String productName, double productPrice) {
        this.productName = productName;
        this.productPrice = productPrice;
    }

    void displayProductDetails() {
        System.out.println("Product Name: " + productName);
        System.out.println("Product Price: " + productPrice);
    }

    public static void main(String[] args){
        Product p1 = new Product();

        p1.setProductDetails("Mobile", 40000.00);
        p1.displayProductDetails();
    }
}
