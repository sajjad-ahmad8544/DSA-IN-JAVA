public class DivisonCasting {
    public static void main(String[] args) {
        int a = 5;
        int b = 2;
        double result1 = a/b;
        double result2 = (double)a/b;
      
        System.out.println("Without casting: " + result1); 
        System.out.println("With casting: "+ result2);


    }
}
