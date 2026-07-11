public class PracticeQs3 {
    public static void main(String[] args) {
        
        Shape s = new Circle();
        s.display();
    }
}

//shape.java

class Shape{
    protected void display(){
        System.out.println("Display-base");
    }
}

class Circle extends Shape{
    @Override
    public void display(){
        System.out.println("Display-derived");
    }
}