
// public class PracticeQs1 {
//     public static void main(String[] args) {
//          Scanner sc = new Scanner(System.in);

//          System.out.println("Enter the real part of the first complex number:");
//          int r1 = sc.nextInt();

//          System.out.println("Enter the imaginary part of first complex number: ");
//           int i1 = sc.nextInt();

//         System.out.println("Enter the real part of the second complex number:");
//         int r2 = sc.nextInt();

//         System.out.println("Enter the imaginary part of second complex number: ");
//         int i2 = sc.nextInt();

//         Complex c1 = new Complex(r1,i1);
//         Complex c2 = new Complex(r2,i2);

//         c1.add(c2);
//         c1.subtract(c2);
//         c1.multiply(c2);

//         sc.close();
//     }
// }

// class Complex{
//     int real;
//     int img;

//     Complex(int r, int i){
//         this.real = r;
//         this.img = i;
//     }

// void add(Complex c){
//     int r = this.real + c.real;
//     int i = this.img + c.img;
//     System.out.println("Sum is: " + r + "+" + i + "i");
// }

// void subtract(Complex c){
//     int r = this.real - c.real;
//     int i = this.img - c.img;
//     System.out.println("Difference is: " + r + " + " + i + "i");
// }

// void multiply(Complex c){
//     int r = (this.real * c.real) - (this.img * c.img);
//     int i = (this.real * c.img) + (this.img * c.real);
//     System.out.println("Product is: " + r + " + " + i + "i");
// }
// }

class PracticeQs1 {
    public static void main(String[] args) {
        Complex c = new Complex(4,5);
        Complex d = new Complex(9,4);

        Complex e = Complex.add(c,d);
        Complex f = Complex.diff(c,d);
        Complex g = Complex.product(c,d);
        e.printComplex();
        f.printComplex();
        g.printComplex();
    }
}
class Complex{
    int real;
    int imag;

    public Complex(int r, int i){ 
        this.real = r;
        this.imag = i;
    }

    public static Complex add(Complex a, Complex b){
        return new Complex((a.real+b.real),(a.imag+b.imag));
    }

    public static Complex diff(Complex a, Complex b){
        return new Complex((a.real-b.real),(a.imag-b.imag));
    }

    public static Complex product(Complex a, Complex b){
        return new Complex(((a.real*b.real)-(a.imag*b.imag)),((a.real*b.imag)+(a.imag*b.real)));
    }
    
    public void printComplex(){
        if(real == 0 && imag != 0){
            System.out.println(imag+"i");
        }else if(imag == 0 && real != 0){
            System.out.println(real);
        }else{
            System.out.println(real+"+"+imag+"i");
        }
    }
}