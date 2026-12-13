package PracticeQuestions;

public class Product {
    String productName;
    int productID;
    double price;
    int quantity;

    void calculateTotalPrice(){
        double totalPrice = price * quantity;
        System.out.println("Product Name: " + productName);
        System.out.println("Product Id: " + productID);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: " + totalPrice);
        }


        public static void main(String[] args){
            Product p1 = new Product();
            p1.productName = "Laptop";
            p1.productID = 555;
            p1.price = 150000;
            p1.quantity = 1;

            p1.calculateTotalPrice();
        }
    }
    

