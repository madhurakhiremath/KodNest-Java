package Scanner;
import java.util.Scanner;
public class Pgm21 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a: ");
        int a = scan.nextInt();
        System.out.println("Enter b: ");
        int b = scan.nextInt();
        int res = a+b;
        System.out.println("The result is: " + res);
        scan.close();
    }
}
