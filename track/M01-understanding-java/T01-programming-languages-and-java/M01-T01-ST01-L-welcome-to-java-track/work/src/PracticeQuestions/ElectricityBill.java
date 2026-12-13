package PracticeQuestions;

public class ElectricityBill {
    String customerName;
    long meterNumber;
    int unitsConsumed;

    void calculateBill() {
      int bill = unitsConsumed * 7;
      System.out.println("Name: " + customerName);
      System.out.println("Number: " + meterNumber);
      System.out.println("Units Consumed: " + unitsConsumed);
      System.out.println("Total Bill: " + bill);
    }


    public static void main(String[] args){
        ElectricityBill bill = new ElectricityBill();
        bill.customerName = "Madhu";
        bill.meterNumber = 123478669L;
        bill.unitsConsumed = 50;

        bill.calculateBill();
    }   
}
