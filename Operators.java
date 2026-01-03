
import java.util.Scanner;

public class Operators {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // System.out.println("Hello + world");
        // System.out.println("Hello" + "world");

//swap 2 numbers
        // int x = 10, y = 20;
        // System.out.println(x + " " + y);
        // //approach 1: using temporary variable
        // // int temp = x;
        // // x = y;
        // // y = temp;

        // //approach 2: addition & subtraction
        // x = x + y;
        // y = x - y;
        // x = x - y;

        // System.out.println(x + " " + y);

        // String str = "Hello";
        // System.out.println(str);

        // System.out.println("Hello"+"world");
        // System.out.println(2+3);
        // System.out.println("2 + 3");
        // System.out.println("2" + "3");
        // System.out.println(2 + 3 + "2" + 2 + 3);
        // System.out.println('2' + '2');

        // char grade = 'A';
        // System.out.println(0 + grade);    //0+65 = 65

        // System.out.println('0' == 0);

        // char digit = '8';
        // int value = (int) digit;
        // System.out.println(value);
        
        // Scanner scn = new Scanner(System.in);
        // int x = scn.nextInt();

        // System.out.println(10 + 0 == 10);
        // System.out.println(10 / 0 == 10);
        // System.out.println(10 * 0 == 10);

        System.out.println(10 + 5 > 4 && 5 + 7 > 10);     //true
        System.out.println(10 + 5 < 4 && 5 + 7 > 10);     //false
        System.out.println(10 + 5 < 4 && 5 / 0 > 10);     //false
        System.out.println(10 + 5 > 4 || 5 + 7 > 10);    
        System.out.println(10 + 5 < 4 || 5 + 7 > 10);
        System.out.println(10 + 5 < 4 || 5 / 0 > 10);
    }
    
}
