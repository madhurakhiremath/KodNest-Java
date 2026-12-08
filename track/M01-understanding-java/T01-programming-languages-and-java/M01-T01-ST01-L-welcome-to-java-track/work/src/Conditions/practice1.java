package Conditions;
public class practice1 {
    public static void main(String[] args) {
        // Declared the Hard Cored Values
        String customerName = "Rahul";
        int unitsConsumed = 350;

        double electricityBill = 0;
        double surgeCharge = 0;
        double totalBill = 0;

        // Calculating the electricity bill

        if(unitsConsumed <= 0) {
            System.out.println("Invalid units");
        }
        else if(unitsConsumed <= 100) {
            electricityBill = unitsConsumed * 2;
        }
        else if(unitsConsumed <= 200) {
            electricityBill = unitsConsumed * 3;
        }
        else if(unitsConsumed <= 300) {
            electricityBill = unitsConsumed * 5;
        }
        else {
            electricityBill = unitsConsumed * 7;
        }

        // Surgecharge calculator
        if(unitsConsumed > 0) {
            if(electricityBill > 1000) {
                surgeCharge = electricityBill * 0.05;
            }
            else {
                surgeCharge = 0;
            }
            totalBill = electricityBill + surgeCharge;
            

            System.out.println("Customer Name: " + customerName);
            System.out.println("Units Consumed: " + unitsConsumed);
            System.out.println("Electricity Bill: " + electricityBill);
            System.out.println("Surcharge: " + surgeCharge);
            System.out.println("Total Bill: " + totalBill);
        }
    }
}
