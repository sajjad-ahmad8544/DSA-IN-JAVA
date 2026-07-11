public class MultilevelInheritance {
    public static void main(String[] args) {
        
        Puppy p = new Puppy();
        p.eat();
        p.bark();
        p.weep();
    }
}

class Animal{
    void eat(){
        System.out.println("Animal eats food");
    }
}

class Dog extends Animal{
    void bark(){
        System.out.println("Dogs barks in night");
    }
}

class Puppy extends Dog{
    void weep(){
        System.out.println("Puppy weeps");
    }
}
