package PracticeQuestions;

public class Rectangle {
    int length;
    int breadth;

    void calculateArea() {
        int area = length * breadth;

        System.out.println("Area of Rectangle");
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Area Of Rectangle: " + area);
    }


    public static void main(String[] args){
        Rectangle R1 = new Rectangle();
        R1.length = 15;
        R1.breadth = 5;

        R1.calculateArea();
    }
}
