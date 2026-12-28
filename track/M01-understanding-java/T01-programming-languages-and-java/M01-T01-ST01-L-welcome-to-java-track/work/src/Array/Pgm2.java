package Array;
import java.util.Scanner;
public class Pgm2 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int a[] = new int[5];
        System.out.println("Enter Array Elements :");
            for(int i=0; i<=a.length-1; i++)
            {
                a[i] = scan.nextInt();
            }
            System.out.println("Array Elements Are :");
            for(int i=0; i<=a.length-1; i++)
                {
                    System.out.println(a[i]);
                }
                int Sum = 0;
                for(int i=0; i<=a.length-1; i++)
                {
                    Sum = Sum+a[i];
                }
                System.out.println("Sum of Array IS : " + Sum);
                scan.close();
    }
    
}
