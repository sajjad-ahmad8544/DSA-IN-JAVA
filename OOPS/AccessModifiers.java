public class AccessModifiers {
    public static void main(String[] args) {
        
        AccessDemo obj = new AccessDemo();
        System.out.println(obj.a);
    
        // System.out.println(obj.d); // private
    }
}

class AccessDemo{
    public int a = 10;
    protected int b = 20;  //accessible in same package and + subclass
    int c = 30;  //default
    private int d = 40;

    void show(){
        System.out.println(a + " " + b + " " + c + " " + d);
    }
}

