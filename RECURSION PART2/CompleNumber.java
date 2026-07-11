
import java.util.Scanner;

public class CompleNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //Input first complex number
        System.out.println("Enter real and imaginary part of first complex number: ");
        int r1 = sc.nextInt();
        int i1 = sc.nextInt();
        Complex c1 = new Complex(r1, i1);

        //Input second complex number
        System.out.println("Enter real and imaginary part of second complex number: ");
        int r2 = sc.nextInt();
        int i2 = sc.nextInt();
        Complex c2 = new Complex(r2, i2);

        //perform operations
        Complex sum = c1.add(c2);
        Complex diff = c1.subtract(c2);
        Complex prod = c1.multiply(c2);

        System.out.println("Sum: ");
        sum.print();

        System.out.println("Difference: ");
        diff.print();

        System.out.println("Product: ");
        prod.print();

        sc.close();
    }
}

class Complex {
    private final int real;
    private final int imag;

    Complex(int real, int imag) {
        this.real = real;
        this.imag = imag;
    }

    Complex add(Complex other) {
        return new Complex(this.real + other.real, this.imag + other.imag);
    }

    Complex subtract(Complex other) {
        return new Complex(this.real - other.real, this.imag - other.imag);
    }

    Complex multiply(Complex other) {
        int r = this.real * other.real - this.imag * other.imag;
        int i = this.real * other.imag + this.imag * other.real;
        return new Complex(r, i);
    }

    void print() {
        if (imag >= 0) {
            System.out.println(real + " + " + imag + "i");
        } else {
            System.out.println(real + " - " + (-imag) + "i");
        }
    }
}
