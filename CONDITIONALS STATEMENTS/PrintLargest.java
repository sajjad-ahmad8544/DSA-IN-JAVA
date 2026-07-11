
import java.util.Scanner;

public class PrintLargest {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      System.out.println("Enetr the First no: ");
      int a = sc.nextInt();

      System.out.println("Enter the Second no: ");
      int b = sc.nextInt();

      if(a>b){
        System.out.println("Largest number is: "+ a);
      }  else if(b>a){
        System.out.println("Largest number is: "+ b);
      }
      else{
        System.out.println("Both are equal.");
      }
    }
}
