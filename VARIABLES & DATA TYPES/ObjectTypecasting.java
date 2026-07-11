public class ObjectTypecasting {
    public static void main(String[] args) {
        
        //Upcasting(Implicit)
        Animal a = new Dog();
        a.sound();

        //Downcasting(Explicit)
        Dog d = (Dog) a;
        d.bark();
    }
}

class Animal{
    void sound(){
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal{
    void bark(){
        System.out.println("Dog barks");
    }
}
