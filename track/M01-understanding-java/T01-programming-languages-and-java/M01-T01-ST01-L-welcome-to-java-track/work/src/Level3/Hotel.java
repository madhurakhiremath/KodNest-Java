package Level3;

public class Hotel {
    String customerName;
    int roomNumber;
    int numberOfDays;
    int pricePerDay;

    void setDetails(String customerName, int roomNumber, int numberOfDays, int pricePerDay) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.numberOfDays = numberOfDays;
        this.pricePerDay = pricePerDay;
    }

    public double calculateBill() {
       return this.numberOfDays * this.pricePerDay;
    }

    void displayDetails() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Number Of Days: " + numberOfDays);
        System.out.println("Price Per Day: " + pricePerDay);
        System.out.println("Total Bill: " + calculateBill());
    }

    public static void main(String[] args){
        Hotel booking = new Hotel();
        
        booking.setDetails("Madhu", 505, 5, 1000);
        booking.displayDetails();
    }
}
