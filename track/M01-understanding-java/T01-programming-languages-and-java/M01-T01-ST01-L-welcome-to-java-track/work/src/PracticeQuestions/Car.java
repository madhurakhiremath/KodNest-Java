package PracticeQuestions;

public class Car {
    String carBrand;
    String carModel;
    String carColour;
    int price;

    void displayCarDetails(){
        System.out.println("Car Brand: " + carBrand);
        System.out.println("Car Model: " + carModel);
        System.out.println("Car Color: " + carColour);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args){
        Car c1 = new Car();
        c1.carBrand = "TATA";
        c1.carModel = "Punch";
        c1.carColour = "Red";
        c1.price = 1200000;

        c1.displayCarDetails();
    }
}

