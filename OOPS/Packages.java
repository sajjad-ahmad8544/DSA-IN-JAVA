import java.util.Scanner; //Built in package
 

public class Packages {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int a = sc.nextInt();
        System.out.println(a);

        //Using user-defined package
        MyClass obj = new MyClass();
        obj.show();
    }
}

// user-defined class kept in same file (package-private)
class MyClass {
    public void show() {
        System.out.println("Hello Package");
    }
}


