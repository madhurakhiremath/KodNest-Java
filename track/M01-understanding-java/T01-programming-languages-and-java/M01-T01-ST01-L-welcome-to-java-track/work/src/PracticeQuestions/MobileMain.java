package PracticeQuestions;

public class MobileMain {
    public static void main(String[] args){
        Mobile phone = new Mobile();
        phone.brand = "Redmi";
        phone.modelName = "Redmi note 17 pro";
        phone.price = 40000;
        
        phone.displayMobileDetails();
    }
}
