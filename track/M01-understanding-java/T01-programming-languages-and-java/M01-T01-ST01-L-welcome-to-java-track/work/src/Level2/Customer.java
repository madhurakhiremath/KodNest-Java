package Level2;

public class Customer {
    String name;
    String email;
    long phoneNumber;

    void setDetails(String name, String email, long phoneNumber) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Email : " + email);
        System.out.println("Phone Number: " + phoneNumber);
    }

    public static void main(String[] args){
        Customer c1 = new Customer();
        
        c1.setDetails("Madhu", "madhu@gmail.com", 6363515943L);
        c1.displayDetails();
    }
    
}
